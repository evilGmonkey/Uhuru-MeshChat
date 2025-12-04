# Contributing to MeshChat

First: thank you. Privacy tools only matter if people build them, maintain them, and improve them.

## Our Philosophy on Contributions

MeshChat is not a product. It's not a company. It's a tool that belongs to everyone who believes in private communication. Your contributions don't make us richer—they make the tool better for everyone.

We welcome:
- Bug fixes
- Performance improvements  
- Security audits (especially security audits)
- Documentation improvements
- Translations
- Accessibility improvements
- Ideas and criticism

## Before You Contribute

### Read the Code

Understand what you're contributing to. This is a privacy tool. Every line of code matters. Every dependency is a potential vulnerability. Every "convenience feature" is a potential data leak.

### Understand the Threat Model

MeshChat is designed to resist mass surveillance and network-level monitoring. It is not designed to resist targeted attacks from well-resourced adversaries. Know the difference.

### Keep It Simple

Complexity is the enemy of security. Before adding a feature, ask yourself:
- Does this add more code?
- Does this add more dependencies?
- Does this add more attack surface?
- Is it worth it?

Often, the answer is no. That's okay. Simplicity is a feature.

## Security Contributions

If you find a security vulnerability:

1. **DO NOT** open a public issue
2. **DO NOT** discuss it in public channels
3. **DO** document it clearly and privately
4. **DO** give us reasonable time to fix it before disclosure

We believe in responsible disclosure. We also believe that all vulnerabilities should eventually be disclosed publicly—users have a right to know.

## Code Standards

### No External Services

MeshChat does not phone home. Ever. For any reason.

- No analytics (not even "anonymous" analytics)
- No crash reporting services
- No feature flags from remote servers
- No "optional" telemetry
- No automatic update checks that leak information

If it communicates with something you don't control, it doesn't belong in MeshChat.

### No Unnecessary Dependencies

Every dependency is code you didn't write and probably didn't audit. Every dependency is a potential supply chain attack.

Before adding a dependency, ask:
- Can we implement this ourselves in under 200 lines?
- Is this dependency actively maintained?
- Who maintains it? Do we trust them?
- What does the dependency depend on?

Often, writing it ourselves is safer.

### No Clever Code

Write code that a security auditor can understand at 3 AM after reviewing twelve other apps. Write code that will still be readable in five years.

- Clear variable names
- Explicit control flow
- Comments explaining *why*, not *what*
- No magic numbers
- No premature optimization

### Privacy by Default

If there's a choice between convenience and privacy, choose privacy. Users can opt into convenience. They shouldn't have to opt out of surveillance.

## Pull Request Process

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Write tests if applicable
5. Update documentation if applicable
6. Submit a pull request with a clear description

### PR Description Should Include:
- What the change does
- Why the change is needed
- Any privacy implications
- Any security implications
- How it was tested

## What We Won't Accept

- Features that require internet connectivity for core functionality
- Analytics or telemetry of any kind
- Closed-source dependencies
- Obfuscated code
- Code we can't understand or audit
- "Social" features that de-anonymize users
- Integrations with centralized services
- Anything that requires user registration

## Recognition

All contributors will be acknowledged unless they prefer to remain anonymous (which we completely understand and respect).

## A Final Word

We're not building MeshChat to make money or gain followers. We're building it because we think it needs to exist. Every contribution, no matter how small, helps prove that people can work together to build tools that serve users rather than exploit them.

The surveillance economy was built by thousands of engineers making small compromises. The privacy alternative will be built by people like you refusing to make those compromises.

Thank you for being part of this.

---

*"The only way to deal with an unfree world is to become so absolutely free that your very existence is an act of rebellion."*
— Albert Camus

