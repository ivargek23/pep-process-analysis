# Report

Pinned commit: `d929e607cdfded60672595f809b2ad377ab9ee26`

## Part 1: Stakeholder map

> PEP (_Python Enhancement Proposal_) is a **design document** containing information in form of technical specifications about Python's features, processes or environment.
> ([PEP 1, "What is a PEP?"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst?plain=1#L11-L18))

### Stakeholders

![Stakeholders](./images/stakeholders.drawio.svg) [Own diagram]

| Group               | Formal role? | Role (in the process)                                                                                                                                                              | Source                                                                                                                                                                                                                                                                                                                                                        |
| ------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| PEP author/Champion | Yes          | Writes the PEP, leads the discussion and builds a consensus around his idea. Anyone can be an author                                                                               | [PEP 1, "Start with an idea for Python"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=Each%20PEP%20must,around%20the%20idea.)                                                                                                                                                                       |
| Sponsor             | Yes          | Guides the author through the logistics of the PEP process (kind of a mentor)                                                                                                      | [PEP 1, "Finding a sponsor"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=The%20sponsor's%20job,of%20the%20header.)                                                                                                                                                                                 |
| PEP editors         | Yes          | In charge of administrative and editorial side of the process, e.g. status changes, PEP numbers, etc. They review a submitted draft looking at structure, formatting and soundness | [PEP 1, "PEP editors"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=PEP%20Editors,and%20pull%20requests.)                                                                                                                                                                                           |
| Steering Council    | Yes          | Accepts or rejects the PEP. They are the final authority for approving PEP.                                                                                                        | [PEP 1, "PEP Review & Resolution"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=PEP%20Review%20&%20Resolution,review%20and%20resolution.)                                                                                                                                                           |
| Typing Council      | Yes          | Issues recommendations to the Steering Council on PEPs that are related to the Python type system. Its members can be sponsors of a PEP.                                           | [PEP 1, "Finding a Sponsor"](<https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=Members%20of%20the%20Typing%20Council%20(PEP%20729)>)                                                                                                                                                                    |
| Packaging Council   | Yes          | Its members can sponsor PEP. PEP 1 does not assign any role to this council's members in deciding about the PEP.                                                                   | [PEP 1, "Finding a Sponsor"](<https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=Members%20of%20the%20Packaging%20Council%20(PEP%20772)>)                                                                                                                                                                 |
| Python core team    | Yes          | They elect the members of the Steering Council. The members of core team can act as sponsors or champions for PEPs. They can also offer to serve as PEP-delegates.                 | [PEP 13, "Prerogatives"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0013.rst#:~:text=Prerogatives,the%20steering%20council.), [PEP 1, "PEP Review & Resolution"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=If%20no%20volunteer,one%20is%20available.) |
| PEP delegates       | Yes          | Decide on a specific PEP on behalf of the Steering Council, once the Council approves a core developer's offer to serve                                                            | [PEP 1, "PEP Review & Resolution"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=A-,n%20individual%20offering%20to,revert%20to%20Draft%20status.,-When)                                                                                                                                              |
| Community           | Yes          | Anyone interested in and knowledgeable about Python can provide feedback on the idea and participate in the PEP's discussion thread.                                               | [PEP 1, "Discussing a PEP"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=thread.-,PEP%20authors%20are%20responsible,use%20their%20discretion%20here.,-Once)                                                                                                                                         |
| Python users        | No           | Write code against the changed language; have no say in whether a PEP is accepted                                                                                                  | [PEP 1, "PEP Audience"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=The%20typical%20primary,across%20multiple%20projects.)                                                                                                                                                                         |
| Library & tool maintainers | No    | Build linters, type checkers, IDEs against the changed language; may comment in discussion but hold no decision-making role                                                        | [PEP 1, "PEP Audience"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=The%20typical%20primary,across%20multiple%20projects.)                                                                                                                                                                         |
| Other Python implementations | No   | Follow the language specification and implement the change in their own codebase; not part of the decision                                                                         | [PEP 1, "PEP Audience"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=The%20typical%20primary,across%20multiple%20projects.)                                                                                                                                                                         |
| Redistributors      | No           | e.g. Linux distributions, which package new releases; affected by the outcome but play no part in deciding it                                                                      | [PEP 1, "PEP Audience"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=The%20typical%20primary,across%20multiple%20projects.)                                                                                                                                                                         |

### Who can propose a change

Anyone can write a PEP and is therefore _PEP Champion_ or _Author_, but in order to submit the proposal and have it considered, the author needs to find a _sponsor_. A sponsor guides the author through the logistics of the process, "somewhat acting like a mentor". If author is a member of any category of people who can sponsor or champion a proposal, they can sponsor their own proposal. Otherwise, they need to find a sponsor from one of these groups. (["PEP 1", "Finding a Sponsor"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=sponsor-,Following%20the%20above%20initial,sponsor%20for%20the%20PEP.,-People))

### Who sponsors or champions a proposal

The **champion** is the author of the PEP. Anyone can _champion_ a proposal by writing the PEP, steering the discussions and coming to the accord with the community. [PEP 1, "Start with an idea for Python"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=Each%20PEP%20must,about%20the%20proposal.)

There are five categories of people who can sponsor a proposal:

1. Members of the Python core team
2. Members of the GitHub "PEP editors" team
3. Members of the Typing Council (PEP 729)
4. Members of the Packaging Council (PEP 772)
5. People appointed by the Steering or Packaging Councils (["PEP 1", "Finding a Sponsor"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=are:-,Members%20of%20the%20Python,Steering%20or%20Packaging%20Councils,-The))

### Who accepts or rejects, and where that authority comes from

Decision about whether a PEP is accepted or rejected is made by the Steering Council. The process starts once the authors open a Steering Council issue. (["PEP 1", "PEP Review & Resolution"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=Once%20the%20authors,Council%20issue%20tracker.))
There are five members of Steering Council which are elected by the Python core team members, with a new council being chosen after every feature release. The Council's authority to decide on PEPs is defined in PEP 13, which lists "accept or reject PEPs" among its powers ([PEP 13, "Powers"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0013.rst?plain=1#L67-L80)). PEP 1 adds that the Council's "design authority derives from their election by the currently active core developers" ([PEP 1, "Python's BDFL"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst?plain=1#L95-L103)). (["PEP 13", "Electing the Council"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0013.rst?plain=1#L98-L132))

Additionally, any core team member who feels competent to decide on a given PEP can offer to serve as its PEP-Delegate by notifying the Steering Council. If the Council approves the offer, the PEP-Delegate has the authority to approve or reject that PEP. (["PEP 1", "PEP Review & Resolution"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst?plain=1#L346-L351))

For PEPs that are related to the Python type system, the Typing Council issues recommendations to the Steering Council. (["PEP 1", "PEP Review & Resolution"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst?plain=1#L352-L355))

### Where discussion happens and who takes part

There are two levels of discussion: the first one happens after author shares their idea on the relevant forum category (the Ideas category of the Python Discourse, or the Typing or Packaging category) to get community's opinion on the quality, relevance and the originality of the idea. [PEP 1, "Start with an idea for Python"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=Each%20PEP%20must,about%20the%20proposal.)

The second level of discussion happens after the PEP is submitted and has a number assigned: a discussion thread is created and linked in the PEP's `Discussions-To` header. The venue must fit the topic, be publicly available and follow the Python Community Code of Conduct; the PEPs category of the Python Discourse is preferred. Anyone interested can take part; the sponsor and PEP editors can advise the authors on the venue [PEP 1, "Discussing a PEP"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=thread.-,PEP%20authors%20are%20responsible,use%20their%20discretion%20here.,-Once). Unless the Steering Council approves otherwise, the final decision is announced in the PEPs category [PEP 1, "PEP Review & Resolution"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst?plain=1#L412-L414).

### Who implements accepted changes

Once a PEP is accepted, its reference implementation must be completed. When it is complete and incorporated into the main source code repository, the status changes to _"Final"_ [PEP 1, "PEP Review & Resolution"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst?plain=1#L416-L418).

PEP 1 recommends developing at least a prototype together with the PEP [PEP 1, "Submitting a PEP"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=time.-,Standards%20Track%20PEPs%20consist,the%20test%20of%20implementation.,-Discussing)

The core team, which has authority over the Python repositories, merges it [PEP 13, "Role"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0013.rst#:~:text=immediately.-,The%20core%20team,by%20the%20steering%20council.,-Note)

### Who is affected without a formal role

PEP 1 names its main audience as the core developers, the Steering Council "as well as developers of other implementations of the Python language specification"; other parts of the community may also use the process [PEP 1, "PEP Audience"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=The%20typical%20primary,across%20multiple%20projects.).

These four groups are marked "No" in the Stakeholders table above - affected by what a PEP decides, but with no formal part in proposing, discussing, or deciding it:
- **Python users**: write code against the changed language
- **Library & tool maintainers**: linters, type checkers, IDEs
- **Other Python implementations**: follow the language specification and implement the change in their own codebase
- **Redistributors**: e.g. Linux distributions, which package new releases

### Lifecycle

![PEP status](./images/statuses.drawio.svg) Redrawn from the [PEP workflow diagram in PEP 1](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=The%20possible%20paths%20of%20the%20status%20of%20PEPs%20are%20as%20follows:) with labels added and more clear representation of the status transitions.

| Status      | Meaning                                                                                                                                                       | Source                                                                                                                                                                                                                                           |
| ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| Draft       | Open for discussion and changes until submitted to the Steering Council or PEP-Delegate                                                                       | [PEP 1](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=PEPs-,Draft%20PEPs%20are%20freely,or%20GitHub%20pull%20request.,-PEP)                                                             |
| Accepted    | Approved; the reference implementation must still be completed                                                                                                | [PEP 1](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=For%20a%20PEP,module%20acceptance%20criteria.)                                                                                    |
| Provisional | "Provisionally Accepted": included in the reference implementation, but more user feedback is needed; can still be Rejected or Withdrawn even after a release | [PEP 1](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst)                                                                                                                                          |
| Final       | Reference implementation complete and incorporated into the main source repository                                                                            | [PEP 1](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=Once%20a%20PEP,changed%20to%20%22Final%22.)                                                                                       |
| Rejected    | Not accepted: "perhaps after all is said and done it was not a good idea"                                                                                     | [PEP 1](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=A%20PEP%20can%20also%20be%20%22Rejected%22.%20Perhaps%20after%20all%20is%20said%20and%20done%20it%20was%20not%20a%20good%20idea.) |
| Withdrawn   | The author decided the PEP is a bad idea, or accepted that a competing proposal is better                                                                     | [PEP 1](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=It%20is%20still,a%20better%20alternative.)                                                                                        |
| Deferred    | No progress is being made; set by the author or an editor, and an editor can return it to Draft                                                               | [PEP 1](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=A%20PEP%20can,to%20draft%20status.)                                                                                               |
| Superseded  | Made obsolete by a different PEP; intended for Informational PEPs                                                                                             | [PEP 1](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=PEPs%20can%20also,replace%20version%201.)                                                                                         |
| Active      | Informational and Process PEPs that are never meant to be completed, e.g. PEP 1 itself                                                                        | [PEP 1](<https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=Some%20Informational%20and,1%20(this%20PEP).>)                                                                                   |

## Part 2: The process in data

### Data parsing and cleaning

I read all **748** PEP files at the pinned commit `d929e607cdfded60672595f809b2ad377ab9ee26` and parsed the RFC 2822 style header of each one (which headers are required and which are optional is defined in [PEP 1, "PEP Header Preamble"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst?plain=1#L620-L646)).
747 records were kept and 1 was excluded. Every count below is produced by the code (`output/cleaning.csv`).

| Rule                                                                             | Records affected | Examples                                                                                                                   |
| -------------------------------------------------------------------------------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------- |
| Status not among the 9 statuses in PEP 1: excluded                               | 1                | [PEP 401](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0401.rst?plain=1)          |
| Type not among the 3 types in PEP 1: excluded                                    | 0                | none                                                                                                                       |
| `Author` header missing or empty                                                 | 0                | none                                                                                                                       |
| Author name variant merged: "Seth Michael Larson" to "Seth Larson"               | 2                | [PEP 811](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0811.rst?plain=1), PEP 761 |
| Author name variant merged: "Marc-Andre Lemburg" to "Marc-André Lemburg"         | 1                | PEP 733                                                                                                                    |
| `Created` header missing                                                         | 0                | none                                                                                                                       |
| `Created` not in dd-mmm-yyyy format                                              | 0                | none                                                                                                                       |
| Undecided Standards Track PEP without `Resolution` header (expected, kept)       | 131              | PEP 809, PEP 558                                                                                                           |
| Decided Standards Track PEP without `Resolution` header (kept, no decision link) | 227              | PEP 205, PEP 284                                                                                                           |
| `Resolution` is a link without a date (kept, no decision date)                   | 167              | [PEP 825](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0825.rst?plain=1), PEP 639 |
| `Resolution` header in an unrecognised format                                    | 0                | none                                                                                                                       |

Decisions behind the table:

- **PEP 401** has a status outside the nine defined in PEP 1, so I excluded it
  rather than guessing a status.
- **Missing `Resolution`** is only a defect for decided PEPs. Draft, Withdrawn and
  Deferred PEPs have no decision, so a missing header there is expected. I count the
  two cases separately so the expected case does not inflate the problem.
- **Link-only `Resolution`:** `Resolution` comes in two shapes, a date with a link, or
  a bare link. The bare link has no decision date, so these PEPs stay in the data but
  cannot be used for any time-to-decision figure.
- **Authors:** only the names are kept; email addresses (including the obfuscated
  `name at domain` form) are dropped by the parser and never stored. The `Author` header is split at
  commas, except for a comma before "Jr." or "Sr." (a name such as "Fred L. Drake, Jr." is one
  author), and a trailing comma is ignored.
- **Name variants:** I grouped all author names by surname and read every group with more than one
  name. Two groups were the same person written two ways (merged, see table); the other seven
  (Cannon, Gonzalez, Meyer, Moore, van Rossum, Smith, Zhu) are different people and were not merged.
  This check only finds variants that share a surname, so a person who appears under two different
  surnames is counted twice.

Of the 747 kept records, 680 `Author` headers use a plain email address and 25 use the obfuscated
"name at domain" form; both are stripped identically. Two files (PEP 160, PEP 205) have a comma
before "Jr." that the splitting rule treats as part of the name, not a separator.

Three quirks in the Git history: 

(1) PEP 248 and 249 both have a `Created` date years before their
first commit (see spot-check) — I use the first commit, not `Created`, as the start of time to
decision. 

(2) A single bulk commit (`f866e774`, 2026-06-15, "Mark various accepted PEPs as Final")
changed the status of 11 PEPs at once, so their recorded decision date is a cleanup date, not the
actual decision date. 

(3) 12 status values in the history are old spellings or typos (e.g.
"acepted", "draught") resolved through an alias map; 22 values fall outside the nine defined
statuses (Incomplete: 20, one empty value, one "April Fool!") and are kept but not classified.

### Status by type

| Type            | Draft | Active | Accepted | Provisional | Deferred | Rejected | Withdrawn | Final | Superseded | Total |
| --------------- | ----- | ------ | -------- | ----------- | -------- | -------- | --------- | ----- | ---------- | ----- |
| Standards Track | 51    | 0      | 10       | 1           | 32       | 116      | 55        | 308   | 16         | 589   |
| Informational   | 4     | 19     | 1        | 0           | 2        | 12       | 11        | 51    | 6          | 106   |
| Process         | 0     | 19     | 1        | 0           | 1        | 3        | 9         | 16    | 3          | 52    |
| All             | 55    | 38     | 12       | 1           | 35       | 131      | 75        | 375   | 25         | 747   |

### Outcomes

Rates are computed for Standards Track PEPs only, because Informational and Process PEPs can
become Final or Active without a decision to accept them. Outcomes are read from the Git history
of each PEP's `Status` header, not the final snapshot, so a PEP that was Withdrawn and later
Superseded is counted as withdrawn. 500 Standards Track PEPs reached a recorded outcome: 326
accepted, 118 rejected (a rejection rate of 26.6 % = 118 / (326 + 118), with withdrawals excluded
from both the numerator and denominator) and 56 withdrawn, reported separately since a
withdrawal is the author's decision, not the decision-makers'. 6 Superseded PEPs have no decision
event in the Git history and are excluded from the outcome counts (see Git history quirks below).

What this number measures: the share of rejections among PEPs that were decided. It leaves out
withdrawn PEPs, so it may understate how many proposals did not get through (an author may withdraw
when rejection is expected). Final and Superseded count proposals that survived to the snapshot.

Time to decision is measured in the Git history, from a PEP's first commit to the commit that
records its final status, not from the `Resolution` header (too sparse, see cleaning decisions).

| Outcome   | Before 2019 (n, median days) | From 2019 (n, median days) |
| --------- | ---------------------------- | -------------------------- |
| Accepted  | 193, 80                      | 133, 130                   |
| Rejected  | 85, 424                      | 33, 210                    |
| Withdrawn | 31, 769                      | 25, 526                    |

Rejection rate among decided PEPs was 30.6 % before 2019 (85 of 278) and 19.9 % from 2019 (33 of 166).

### Participation

371 distinct author names appear across 747 PEPs. 202 of the 371 wrote exactly one PEP. The ten most
frequent authors account for 309 of 1167 author slots (one author slot is one author on one PEP, so a
co-authored PEP counts once per author); the most frequent author wrote 53 PEPs and the tenth 15.
I report the pattern, not the individuals.

What this number measures: names listed in the `Author` header at the pinned commit. It does not
measure who wrote the text, reviewed it or influenced the discussion, and it depends on how well name
variants were merged (see the cleaning decisions).

54.4 % of authors (202 of 371) wrote exactly one PEP; the top ten hold 26.5 % of all author slots
(309 of 1167).

### Change over time

PEPs created per year and the number of authors writing their first PEP in each year are printed by the code. Comparing the years 2012 to 2018 with 2019 to 2025, the number of new authors per year rose from 12.3 to 19.6. 2026 is a partial year and is left out. "New author" means the first PEP in this data, so the numbers for the first years of the process (2000 to 2003) are not comparable.

This is a correlation around one date, not evidence that a change in the process caused it.

The Steering Council model took over PEP decision-making from the BDFL in 2019; PEP 13 documents the council and PEP 8016 (the governance proposal that created it), created 01-Nov-2018 and Accepted, is the proposal that was implemented. I use 2019-01-01 as the split.

### Spot-check

I compared what the code reported with the files at the pinned commit.

| PEP                                                                                                                                                                                                                             | Code reported                       | Repository shows                                                                                                                 | Result                                                                                          |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------- | -------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------- |
| [248](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0248.rst?plain=1) and [249](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0249.rst?plain=1) | `Created` 1996-05-08 and 1999-04-12 | first commit of both files is `8f8671da`, 2001-03-29 (`git log --follow --format='%h %ad %s' --date=short -- peps/pep-0248.rst`) | the header date is about 4.9 and 2.0 years earlier than the date the PEP entered the repository |
| [401](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0401.rst?plain=1)                                                                                                                   | excluded, status not among the nine | `Status: April Fool!`, `Type: Process`                                                                                           | confirmed: not one of the nine statuses in PEP 1                                                |
| [728](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0728.rst?plain=1)                                                                                                                   | `Resolution` with a date            | ``Resolution: `15-Aug-2025 <...>`__``                                                                                            | confirmed                                                                                       |
| [825](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0825.rst?plain=1)                                                                                                                   | `Resolution` as a link, no date     | `Resolution: https://discuss.python.org/...` (bare URL, no date)                                                                 | confirmed                                                                                       |
| [811](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0811.rst?plain=1)                                                                                                                   | author merged to "Seth Larson"      | `Author: Seth Michael Larson <seth@python.org>`                                                                                  | confirmed                                                                                       |

### The number I trust least

The number I trust least is time to decision. It is measured from a PEP's first commit to the commit that changes its `Status` header, but that end point is pretty often a cleanup commit rather than the real decision (e.g. the 2026-06-15 bulk commit marking 11 PEPs Final at once), and the start point assumes the first commit reflects when the PEP was actually proposed, which PEP 248 and 249 show is not always true.

## Part 3: Trace one change

**PEP 701 — Syntactic formalization of f-strings** (Standards Track, released in Python 3.12).

I decided to trace this PEP because its process is well documented and there was a significant community engagement in the discussions. 

| Stage | What happened | Who | Source |
| --- | --- | --- | --- |
| Initial exploration | Pablo Galindo proposes moving f-string parsing out of hand-written C code into CPython's formal PEG grammar, on the python-dev mailing list | Pablo Galindo Salgado (CPython core developer) | [python-dev thread "f-strings in the grammar," 20-Sep-2021](https://mail.python.org/archives/list/python-dev@python.org/thread/54N3MOYVBDSJQZTU6MTCPLUPIFSDN5IS) |
| Language Summit | Same proposal presented to core developers at the 2022 Python Language Summit; well received, feedback sought from IDE maintainers | Pablo Galindo Salgado | [2022 Python Language Summit writeup, 11-May-2022](https://pyfound.blogspot.com/2022/05/the-2022-python-language-summit-f.html) |
| PEP created | PEP 701 created, formalizing the proposal: lift f-string grammar restrictions (nested quotes, backslashes, multi-line expressions) via the PEG parser | Authors: Pablo Galindo Salgado, Batuhan Taskaya, Lysandros Nikolaou, Marta Gómez Macías (all CPython core developers) | [PEP 701, Created 15-Nov-2022](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0701.rst?plain=1) |
| Discussion | Public discussion thread in the PEPs category, 100+ replies over several months covering grammar edge cases, tokenizer changes, and backward compatibility for tools that parse f-strings | PEP authors, core developers, third-party tool maintainers (e.g. Black, ruff) | [Discourse thread "PEP 701 – Syntactic formalization of f-strings"](https://discuss.python.org/t/pep-701-syntactic-formalization-of-f-strings/22046) |
| Decision | Steering Council accepted the PEP | Thomas Wouters, posting on behalf of the Steering Council (Pablo Galindo recused as a PEP author) | [Resolution, 14-Mar-2023](https://discuss.python.org/t/pep-701-syntactic-formalization-of-f-strings/22046/119) |
| Implementation | Reference implementation merged into CPython: new tokenizer/parser support for the relaxed f-string grammar, tracked in a dedicated issue with a dozen follow-up PRs | Core developers (implementation led by the PEP authors) | [cpython PR #102855, "Initial implementation of PEP 701"](https://github.com/python/cpython/pull/102855), [tracking issue gh-102856](https://github.com/python/cpython/issues/102856) |
| Release | Shipped in Python 3.12, documented in the "What's New" page | Python release managers / docs team | [What's New in Python 3.12 — PEP 701](https://docs.python.org/3/whatsnew/3.12.html) |

The gap between the first public proposal (September 2021) and the PEP's creation (November 2022) — over a year — shows the PEP document itself is usually the formalization of an idea the community has already seen, not its origin, matching PEP 1's description of starting "with an idea" before any document exists.

This traces the same path as Part 1's stakeholder map: an idea from core developers becomes a PEP,
is discussed publicly, decided by the Steering Council (the author recusing himself matches the
"PEP Review & Resolution" rule in Part 1), implemented by the core team, and released — with the
status changing from Draft to Accepted to Final exactly as described in the Lifecycle table.

## Part 4: Interpretation

Comparing documentation against history directly: PEP 1 describes the `Resolution` header as the
record of how and when a PEP was decided, but only 227 of the circa 451 decided Standards Track PEPs
carry one (Part 2) — most decisions are not documented the way PEP 1 implies, and the Git history,
not the header, is the only reliable source for time to decision. PEP 1 also describes becoming
"Final" as a per-PEP event, completed once that PEP's own reference implementation lands, but a
single commit on 2026-06-15 marked 11 accepted PEPs Final at once, which looks like an editor's
batch cleanup rather than 11 independent completions on the same day. The `Created` header, which
PEP 1 treats as a PEP's birth date, is contradicted by history for PEP 248 and 249, whose `Created`
dates predate their first commit by years (Part 2 spot-check). PEP 1 also defines the header
preamble in detail — exact required and optional headers, a fixed `dd-Mon-yyyy` date format, one
documented shape for `Resolution` — but the parser needed an alias map for 12 old or misspelled
`Status` values, found two incompatible shapes of `Resolution` (167 PEPs use the undated one), and
had to special-case two files where a comma before "Jr."/"Sr." breaks the documented comma-separated
`Author` list (Part 2 cleaning table); the header format is a specification that real submissions
only approximate. Where the two sources agree: PEP 1
and PEP 13 name the Steering Council as the final decision-maker, and the data confirms this is not
nominal — 500 of 589 Standards Track PEPs do reach a recorded outcome, and both the rejection rate
and time to decision shift in the direction the documented 2019 governance change would predict.

The data in Part 2 confirms the formal process described in Part 1: decisions are concentrated in
a small group (the Steering Council and PEP-Delegates), and the record shows this is not just
nominal — most Standards Track PEPs do get resolved, not abandoned. 500 of 589 Standards Track
PEPs reached a recorded outcome (326 accepted, 118 rejected, 56 withdrawn). A further 6 Superseded
PEPs have no outcome recorded in the Git history (see Part 2) and are excluded, leaving 83 still
Draft (51) or Deferred (32); a 26.6 % rejection rate among decided PEPs is one possible sign that the editor/sponsor gate
described in Part 1 (finding a sponsor, editor review before a submission is even considered)
filters out weak proposals before they reach a Council vote — but this is a hypothesis, not a
finding: nothing in Part 2 counts how many ideas never find a sponsor or are rejected informally
before becoming a numbered PEP, so the data cannot actually confirm or rule this out.

Where exactly the process is slow is only partly visible in the data: Part 2 measures the total
time from a PEP's first commit to its recorded decision, not the duration of each stage inside that
window (finding a sponsor, reaching consensus, waiting for a Council decision, completing the
implementation). The PEP 701 trace suggests consensus-building was the largest piece — about four
months of public discussion before the Council decided — but one example is not a measurement of
where the process is generally slowest.

The 2019 governance change (Part 1's Steering Council, created by PEP 8016, cited in Part 2)
coincides with two measurable shifts: new authors per year rose from 12.3 to 19.6, and the
rejection rate among decided PEPs fell from 30.6 % to 19.9 %, while the median time to an accepted
decision roughly doubled (80 to 130 days). Taken together this reads as a process that opened up to
more participants and became slower but less likely to end in outright rejection — consistent with
a move from one BDFL's judgment to a five-person Council that discusses and documents its reasoning,
as PEP 13 describes. This is a correlation around one date, not proof of causation; other changes in
the Python community (growth of the user base, the forum move to Discourse) happened around the
same time and are not ruled out.

The PEP 701 trace in Part 3 is a concrete example of what Parts 1 and 2 describe as an abstraction: an idea from core developers, public discussion with outside tool maintainers, a Council decision with the author recusing himself (exactly the conflict-of-interest handling implied by PEP 1's "PEP Review & Resolution" rules), and an implementation merged by the core team before release -
the same path as the Lifecycle diagram in Part 1, and a Standards Track PEP accepted well within
the 130-day post-2019 median from Part 2 (Created 15-Nov-2022, Resolution 14-Mar-2023, about 119
days).

The weakest link in this interpretation is the one flagged in Part 2: time to decision is measured
from a PEP's first Git commit, which is not always when the proposal was actually made (PEP 248 and
249 show gaps of years), and the end point is sometimes a bulk cleanup commit rather than the actual
decision moment. The participation and rejection-rate figures rest on the author-name and status
cleaning rules in Part 2, which only catch name variants sharing a surname and status spellings
already seen in this dataset — so some matches might be missed rather than wrongly merged.
