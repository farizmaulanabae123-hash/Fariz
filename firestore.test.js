const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user cannot read or write any collection", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("favorites").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Anon",
      premiumActive: false,
      completedCount: 0,
      createdAt: new Date(Date.now() - 1000),
      updatedAt: new Date(Date.now() - 1000),
    })
  );
});

test("Owner can create and update user profile, cross-user blocked", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 2000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Sari Seniman",
      premiumActive: false,
      completedCount: 0,
      createdAt: now,
      updatedAt: now,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      premiumActive: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject ghost field / immutable createdAt tamper / cross-user access
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).update({ premiumActive: true, updatedAt: new Date(Date.now() - 500) }));
});

test("Owner can manage favorites, custom tutorials, and saved drawings", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 2000);

  // Favorites
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("favorites").doc("anime_wajah").set({
      userId: ALICE_UID,
      tutorialId: "anime_wajah",
      title: "Wajah Anime",
      category: "Anime",
      difficultyMode: "PEMULA",
      createdAt: now,
    })
  );
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("favorites").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("favorites").get());

  // Custom Premium Tutorial
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("custom_tutorials").doc("custom_1").set({
      userId: ALICE_UID,
      title: "Kucing Oren Lucu",
      category: "Premium AI",
      difficultyMode: "MENENGAH",
      summary: "Panduan menggambar kucing dari foto galeri.",
      steps: [
        {
          stepNumber: 1,
          title: "Bentuk Kepala",
          instruction: "Gambar lingkaran besar di tengah kanvas.",
          strokes: [{ colorHex: "#3E38D6", width: 4.0, closed: true, points: [0.3, 0.3, 0.7, 0.3, 0.7, 0.7] }],
        },
      ],
      createdAt: now,
      updatedAt: now,
    })
  );

  // Saved Drawing
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("saved_drawings").doc("draw_1").set({
      userId: ALICE_UID,
      tutorialId: "anime_wajah",
      tutorialTitle: "Wajah Anime",
      category: "Anime",
      difficultyMode: "PEMULA",
      completedSteps: 6,
      totalSteps: 6,
      strokes: [
        { colorArgb: 4279769126, strokeWidth: 6.0, points: [0.2, 0.2, 0.5, 0.5] },
      ],
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("saved_drawings").doc("draw_1").update({
      completedSteps: 6,
      strokes: [
        { colorArgb: 4279769126, strokeWidth: 6.0, points: [0.2, 0.2, 0.5, 0.5, 0.8, 0.2] },
      ],
      updatedAt: new Date(Date.now() - 1000),
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("saved_drawings").doc("draw_bad").set({
      id: "draw_bad",
      userId: ALICE_UID,
      tutorialId: "anime_wajah",
      tutorialTitle: "Bad",
      category: "Anime",
      difficultyMode: "PEMULA",
      completedSteps: 1,
      totalSteps: 6,
      strokes: [],
      createdAt: now,
      updatedAt: now,
    })
  );
});
