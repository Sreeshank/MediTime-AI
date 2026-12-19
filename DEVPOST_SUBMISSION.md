# MediTime AI
From prescription to daily care, even without the internet.

## Inspiration and problem
A family may have two printed plans, an old carton and a phone full of reminders. What changed, and what still needs clarification?

## What it does
The app highlights printed source text, compares a reviewed row with local records and asks before changing reminders. It also shows when reminder logs tend to remain unconfirmed.

## How we built it
Kotlin, Compose, CameraX, bundled ML Kit, local rules, Room, AlarmManager and a profile-specific logistic regression. See ARCHITECTURE.md and README.md for setup.

## Challenges and lessons
A fraction can look like a whole number after text extraction. An omitted row does not prove a medicine stopped. We added review steps and checks for ambiguous inputs. Synthetic measurements are reported separately from real-world claims.

## Accomplishments and potential impact
Connecting visible document evidence with existing reminders could help families prepare questions for a clinician. No clinical benefit has been measured.

## Responsible AI and roadmap
No AI-driven dose decisions. See AI_SAFETY.md and KNOWN_LIMITATIONS.md. Future work includes broader document layouts, persistent discrepancy review and native-speaker evaluation.

## Before submission
Confirm eligibility, deadline and permission to use the prior project. Add accurate team information, repository and APK links, verified screenshots and a narrated demonstration. Test anonymous access. Credit all prior work and tools. Do not submit automatically.
