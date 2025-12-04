# MeshChat

**Your voice. Your choice. No permission required.**

---

## Why This Exists

We live in an age where every message you send travels through servers owned by corporations who read, analyze, and profit from your words. Where governments demand backdoors into your private conversations. Where "free" communication platforms are free because *you* are the product.

They told us connectivity would liberate us. Instead, we built our own surveillance infrastructure and handed them the keys.

**MeshChat exists because privacy is not a feature—it's a fundamental human right.**

This is not another messaging app. This is a return to what communication should have always been: a direct line between human beings, with no middleman, no server logs, no corporate oversight, and no government backdoor.

When you speak to someone through MeshChat, your words travel directly from your device to theirs through the air itself—Bluetooth radio waves that touch no infrastructure, pass through no data centers, and leave no trace on any system you don't control.

---

## The Problem

Every major messaging platform today operates on the same broken model:

1. Your message leaves your device
2. It travels to *their* servers
3. They store it, scan it, analyze it
4. Maybe—if they feel like it—they send it to your recipient
5. They keep records of who you talked to, when, and what you said

Even "encrypted" messaging apps require you to trust that *they* implemented encryption correctly, that *they* won't be compelled to compromise it, that *their* servers won't be breached.

**Trust is the vulnerability.**

---

## The Solution

MeshChat removes the need for trust by removing the infrastructure entirely.

- **No servers.** Messages travel device-to-device via Bluetooth.
- **No accounts.** You are identified only by a randomly generated pseudonym.
- **No phone numbers.** No email. No identity verification of any kind.
- **No internet required.** Works in airplane mode, in the wilderness, during blackouts, during shutdowns.
- **No company.** There is no MeshChat Inc. to subpoena. No database to hack. No executives to pressure.
- **No logs.** We can't hand over what we never had.

When the network is down—whether by disaster or by design—MeshChat keeps working. When they cut the internet to silence dissent, MeshChat keeps working. When you simply want to speak privately with another human being, MeshChat just works.

---

## How It Works

MeshChat creates a **mesh network** using Bluetooth Low Energy. Every device running MeshChat becomes a node in a decentralized network.

```
[You] ~~~Bluetooth~~~ [Stranger's Phone] ~~~Bluetooth~~~ [Friend]
         (relays your message automatically)
```

Messages hop from device to device until they reach their destination. The person relaying your message never sees its contents—their phone just passes it along like a sealed envelope.

**Range:** Direct connection ~100 meters. With mesh relay through other users, theoretically unlimited.

**Privacy:** Messages carry only your chosen pseudonym. No device identifiers. No phone numbers. No location data. Nothing that ties your words to your physical identity.

---

## Features

### What It Does
- 📡 **Offline Messaging** — Works without WiFi, cellular, or any internet connection
- 🎭 **Anonymous Identity** — Auto-generated pseudonyms like "Swift-Fox-42"
- 🔀 **Mesh Relay** — Messages hop through nearby devices to extend range
- 📢 **Broadcast Mode** — Alert everyone nearby in emergencies
- 📱 **Viral Distribution** — Share the app itself via Bluetooth, no app store needed
- 🖼️ **Image Sharing** — Send photos directly via WiFi Direct
- 🔋 **Battery Efficient** — Designed for extended use when power is scarce

### What It Doesn't Do
- ❌ No user tracking
- ❌ No analytics
- ❌ No ads
- ❌ No data collection
- ❌ No accounts
- ❌ No servers
- ❌ No cloud anything
- ❌ No phone home
- ❌ No terms of service (do what you want)
- ❌ No permission needed from anyone

---

## Use Cases

**The scenarios where MeshChat matters most:**

- **Protests & Civil Unrest** — When authorities shut down cellular networks to disperse crowds and silence coordination
- **Natural Disasters** — When infrastructure fails and you need to reach loved ones or coordinate relief
- **Concerts & Festivals** — When cell towers are overwhelmed by crowds
- **Remote Areas** — Where there simply is no coverage
- **Authoritarian Regimes** — Where the internet is censored and monitored
- **Schools & Workplaces** — Where WiFi is locked down but you still have something to say
- **The Everyday** — Because wanting privacy doesn't mean you have something to hide

---

## The Right to Whisper

Throughout human history, people could speak privately. You could whisper to a friend, pass a note, have a conversation that existed only between the two of you and then vanished into memory.

The digital age attempted to eliminate this basic human capability. Every text, every call, every message—recorded, stored, analyzed. The right to whisper was stolen from us so gradually we barely noticed.

**MeshChat is not revolutionary technology. It's a restoration of something we should never have lost.**

---

## Building & Installation

```bash
# Clone the repository
git clone https://github.com/yourusername/MeshChat.git

# Open in Android Studio and build
./gradlew assembleDebug

# Or install the release APK directly
adb install app/build/outputs/apk/release/app-release.apk
```

**No Google Play. No app store approval. No gatekeepers.**

The app can also be shared directly between devices using the built-in "Share App" feature—Bluetooth to Bluetooth, person to person, the way software distribution should work.

---

## Technical Details

| Component | Implementation |
|-----------|----------------|
| Platform | Android 6.0+ (API 23) |
| Language | Kotlin |
| UI | Jetpack Compose |
| Networking | Bluetooth Low Energy + WiFi Direct |
| Storage | Room (local only) |
| Architecture | MVVM + Clean Architecture |

**No external dependencies. No SDKs phoning home. No third-party analytics.**

---

## Philosophy

This project operates on a few core beliefs:

1. **Privacy is a right, not a privilege.** You shouldn't need to justify wanting a private conversation.

2. **Decentralization is resilience.** Anything with a central point of control has a central point of failure—and compromise.

3. **Technology should empower individuals.** Not corporations. Not governments. People.

4. **Complexity is the enemy of security.** The fewer moving parts, the fewer places to hide a backdoor.

5. **Free as in freedom.** This code is yours. Audit it. Modify it. Distribute it. No permission needed.

---

## Contributing

This project belongs to everyone who believes in it. Contributions welcome:

- Security audits (please, find the holes before someone else does)
- Performance improvements (especially for older devices)
- Translations (privacy is a universal need)
- Documentation (help others understand and trust the code)

---

## Disclaimer

MeshChat is a tool. Like any tool, it can be used for good or ill. We built it because we believe the world needs more privacy, not less. We believe that the ability to speak freely without surveillance is fundamental to human dignity.

We do not control how you use it. We cannot control how you use it. That's the point.

**Your communication. Your responsibility. Your freedom.**

---

## License

MIT License — Do whatever you want with this. Seriously.

---

*"Privacy is not something that I'm merely entitled to, it's an absolute prerequisite."*
— Marlon Brando

*"Arguing that you don't care about privacy because you have nothing to hide is like arguing that you don't care about free speech because you have nothing to say."*
— Edward Snowden

---

**MeshChat** — Because some conversations are nobody's business but yours.
