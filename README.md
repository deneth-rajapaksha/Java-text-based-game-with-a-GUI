# Kapila vs CryKoha ☕🪄
*A Swing-based choice RPG — “Koaw Koaw!!”*

---

## 🔥 Description

"Kapila vs CryKoha" is a **word-based Java adventure game** built using **Vanilla Java (Swing GUI)**.  
This is the *first step* toward developing a full 2D pixel RPG based on the same lore.

You play as **Kapila**, a chaotic content creator dragged into a surreal battle against the legendary **CryKoha** and his squad of weirdos — from **TikTok Malli** to **Salmon Padirimuni** and **Ux Orb** the alien.  
Expect some pure *local Sri Lankan chaos* mixed with geeky humor and slang.
> “Adooo Koaw Koaw eka gahapan ban...!”

This version focuses on **learning and sharpening Java basics** — event handling, GUI layouts, branching logic, and player state management.

**Used Tech / Libraries**
- 🖥️ Java Swing (JFrame, JPanel, JButton, JTextArea)
- 🧠 Java AWT (Font, Color, Layout)
- 🎮 Simple state machine using `position` and `ChoiceHandler`
- 💀 Player stats tracking (HP, Harpic count, Weapon type)

---

## 🧩 Current Plan

This is **Phase 1** — the *Word-Based RPG*.  
Next up, the plan is to:
- Rewrite the **Padirimuni Arc and onwards** with new branching story logic
- Transition into a **pixel RPG** (Vanilla Java Graphics)
- Add proper **sprite movement, battles, maps, and items**

---

## 🛠️ Changes / Fix Log (Latest Update)

✅ **Major Fixes & Features Implemented**
1. Added **full HP system** — player dies instantly if `HP <= 0`
2. Added **Harpic logic**
    - Gain +1 Harpic after safe (non-HP-loss) actions
    - Use Harpic to heal +5 HP
    - If you try to use Harpic without any → -10 HP penalty
3. Added **Harpic count** to player panel
4. Fixed **screen layout** for consistent button alignment and text wrapping
5. Added **death and restart** functionality
6. Locked weapons to only `Hand` (default) and `Magic Tome` (after meeting Goat_Die_Pie)
7. Prevented progressing with **empty or invalid choices**
8. Added **all dialogues** from the original story file
9. Improved UI spacing (better readability and layout consistency)

🧩 Minor Fixes:
- Button focus highlighting removed (`setFocusPainted(false)`)
- Fonts unified (`Times New Roman`, 28–76pt)
- Ensured live updates for HP, weapon, and Harpic labels

---

## 🎮 How to Play

1. **Run the Game**
   ```bash
   javac Game.java
   java Game
