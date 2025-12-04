# Security Policy

## Our Commitment

MeshChat exists to protect privacy. Security is not a feature—it's the entire point.

We take every security report seriously. We will investigate every report. We will fix every legitimate vulnerability.

## Reporting a Vulnerability

**DO NOT** report security vulnerabilities through public GitHub issues.

Instead, please report them privately. We are working on setting up a secure reporting channel. In the meantime:

1. Document the vulnerability clearly
2. Include steps to reproduce
3. If possible, include a suggested fix
4. Email details to the maintainers (check the repository for contact info)

## What We Consider Security Issues

- Anything that could de-anonymize users
- Anything that could leak message content
- Anything that could leak metadata (who talked to whom, when)
- Anything that could allow remote code execution
- Anything that could allow unauthorized access to stored messages
- Any bypass of the mesh protocol that could enable interception

## What We DON'T Consider Security Issues

- Features working as designed (even if you disagree with the design)
- Issues requiring physical access to an unlocked device (that's your security boundary)
- Theoretical attacks requiring resources beyond most adversaries
- "Vulnerabilities" in features we explicitly don't support

## Response Timeline

- **Acknowledgment:** Within 48 hours
- **Initial Assessment:** Within 7 days
- **Fix Development:** Depends on severity (critical: days, high: weeks)
- **Public Disclosure:** After fix is available, coordinated with reporter

## Security Design Principles

MeshChat is designed with these principles:

### 1. No Trusted Third Party
We don't trust ourselves. The system is designed so that even a malicious developer cannot compromise user privacy (without changing the public code).

### 2. Minimal Attack Surface
Less code = fewer bugs = fewer vulnerabilities. We actively resist feature creep.

### 3. Local-First
All data stays on device. Nothing leaves without explicit user action.

### 4. Fail Secure
When something goes wrong, the failure mode should be "message doesn't send" not "message sends insecurely."

### 5. Defense in Depth
We assume each layer will be broken. Multiple layers provide redundancy.

## Known Limitations

In the interest of transparency, here's what MeshChat does NOT protect against:

1. **Physical Device Access:** If someone has your unlocked phone, they can read your messages.

2. **Compromised Device:** If your device has malware, no app can protect you.

3. **Screenshot/Recording:** The person you're talking to can always record the conversation.

4. **Traffic Analysis:** Sophisticated adversaries can potentially determine that you're using MeshChat, though not message contents.

5. **Direction Finding:** Bluetooth signals can be triangulated by sophisticated adversaries.

6. **Quantum Computing:** Our cryptography may be vulnerable to future quantum attacks (though message content isn't encrypted by default in MVP).

## Bug Bounty

We don't currently have a formal bug bounty program, but significant security findings will be acknowledged publicly (or anonymously, your choice) and may receive compensation as the project grows.

## Audit History

MeshChat has not yet undergone a formal security audit. We welcome security researchers to examine our code and report findings.

---

*Security through obscurity is no security at all. Everything is open. Everything is auditable. That's the only security we trust.*

