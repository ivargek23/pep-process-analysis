# Report

Pinned commit: `d929e607cdfded60672595f809b2ad377ab9ee26`

## Part 1: Stakeholder map

> PEP (_Python Enhancement Proposal_) is a **design document** containing information in form of technical specifications about Python's features, processes or environment.
> ([PEP 1, "What is a PEP?"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst?plain=1#L11-L18))

### Stakeholders

![Stakeholders](./images/stakeholders.drawio.svg) [Own diagram]

| Group               | Role (in the process)                                                                                                                                                              | Source                                                                                                                                                                                                                                                                                                                                                        |
| ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| PEP author/Champion | Writes the PEP, leads the discussion and builds a consensus around his idea. Anyone can be an author                                                                               | [PEP 1, "Start with an idea for Python"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=Each%20PEP%20must,around%20the%20idea.)                                                                                                                                                                       |
| Sponsor             | Guides the author through the logistics of the PEP process (kind of a mentor)                                                                                                      | [PEP 1, "Finding a sponsor"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=The%20sponsor's%20job,of%20the%20header.)                                                                                                                                                                                 |
| PEP editors         | In charge of administrative and editorial side of the process, e.g. status changes, PEP numbers, etc. They review a submitted draft looking at structure, formatting and soundness | [PEP 1, "PEP editors"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=PEP%20Editors,and%20pull%20requests.)                                                                                                                                                                                           |
| Steering Council    | Accepts or rejects the PEP. They are the final authority for approving PEP.                                                                                                        | [PEP 1, "PEP Review & Resolution"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=PEP%20Review%20&%20Resolution,review%20and%20resolution.)                                                                                                                                                           |
| Typing Council      | Issues recommendations to the Steering Council PEPs that are related to the Python type system. Its members can be sponsors of a PEP.                                              | [PEP 1, "Finding a Sponsor"](<https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=Members%20of%20the%20Typing%20Council%20(PEP%20729)>)                                                                                                                                                                    |
| Packaging Council   | Its members can sponsor PEP. PEP 1 does not assign any role to this council's members in deciding about the PEP.                                                                   | [PEP 1, "FInding a Sponsor"](<https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=Members%20of%20the%20Packaging%20Council%20(PEP%20772)>)                                                                                                                                                                 |
| Python core team    | They elect the members of the Steering Council. The members of core team can act as sponsors or champions for PEPs. They can also offer to serve as PEP-delegates.                 | [PEP 13, "Prerogatives"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0013.rst#:~:text=Prerogatives,the%20steering%20council.), [PEP 1, "PEP Review & Resolution"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=If%20no%20volunteer,one%20is%20available.) |
| PEP delegates       | Decide on a specific PEP on behalt of the Steering Council when approved by the Council                                                                                            | [PEP 1, "PEP Review & Resolution"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=A-,n%20individual%20offering%20to,revert%20to%20Draft%20status.,-When)                                                                                                                                              |
| Community           | Anyone interested in and knowledgeable about Python can provide feedback on the idea and participate in the PEP's discussion thread.                                               | [PEP 1, "Discussing a PEP"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=thread.-,PEP%20authors%20are%20responsible,use%20their%20discretion%20here.,-Once)                                                                                                                                         |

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

Decision about whether a PEP is accepted or rejected is made by the Steering Council. The proces starts once the authors open a Steering Council issue. (["PEP 1", "PEP Review & Resolution"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=Once%20the%20authors,Council%20issue%20tracker.))
There are five members of Steering Council which are elected by the Python core team members, with a new council being chosen after every feature release. The Council's authority to decide on PEPs is defined in PEP 13, which lists "accept or reject PEPs" among its powers ([PEP 13, "Powers"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0013.rst?plain=1#L67-L80)). PEP 1 adds that the Council's "design authority derives from their election by the currently active core developers" ([PEP 1, "Python's BDFL"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst?plain=1#L95-L103)). (["PEP 13", "Electing the Council"](https://peps.python.org/pep-0013/#:~:text=public.-,Electing%20the%20council,be%20chosen%20at%20random.,-Each))

Additionally, there are PEP delegates who are appointed by the Steering Council to make decisions on PEPs.
Alternatively, any core team member who feels competent for deciding on a request can request to get rights to make a decision on the given PEP. (["PEP 1", "PEP Review & Resolution"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst?plain=1#L346-L351))

FOr PEPs that are related to the Python type system, the Typing Council issues recommendations to the Steering Council. (["PEP 1", "PEP Review & Resolution"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst?plain=1#L346-L351))

### Where discussion happens and who takes part

There are two levels of discussion: the first one happens after author shares their idea on the relevant forum category (the Ideas category of the Python Discourse, or the Typing or Packaging category) to get community's opinion on the quality, relevance and the originality of the idea. [PEP 1, "Start with an idea for Python"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=Each%20PEP%20must,about%20the%20proposal.)

The second level of discussion happens after the PEP is submitted and has a number assigned: a discussion thread is created and linked in the PEP's `Discussions-To` header. The venue must fit the topic, be publicly available and follow the Python Community Code of Conduct; the PEPs category of the Python Discourse is preferred. Anyone interested can take part; the sponsor and PEP editors can advise the authors on the venue [PEP 1, "Discussing a PEP"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=thread.-,PEP%20authors%20are%20responsible,use%20their%20discretion%20here.,-Once). The final decision is announced in the PEPs category [PEP 1, "PEP Review & Resolution"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst?plain=1#L346-L351).

### Who implements accepted changes

Once a PEP is accepted, its reference implementation must be completed. When it is complete and incorporated into the main source code repository, the status changes to _"Final"_ [PEP 1, "PEP Review & Resolution"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst?plain=1#L346-L351).

PEP 1 recommends developing at least a prototype together with the PEP [PEP 1, "Submitting a PEP"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=time.-,Standards%20Track%20PEPs%20consist,the%20test%20of%20implementation.,-Discussing)

The core team, which has authority over the Python repositories, merges it [PEP 13, "Role"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0013.rst#:~:text=immediately.-,The%20core%20team,by%20the%20steering%20council.,-Note)

### Who is affected without a formal role

PEP 1 names its main audience as the core developers, the Steering Council "as well as developers of other implementations of the Python language specification"; other parts of the community may also use the process [PEP 1, "PEP Audience"](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0001.rst#:~:text=The%20typical%20primary,across%20multiple%20projects.).

Groups affected by the outcome without a formal role:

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

I read all **748** PEP files at the pinned commit `d929e607cdfded60672595f809b2ad377ab9ee26`
and parsed the RFC 2822 style header of each one (the header rules are in PEP 1).
747 records were kept and 1 was excluded. Every count below is produced by the code
(`output/cleaning.csv`).

| Rule                                                                             | Records affected | Examples                                                                                                          |
| -------------------------------------------------------------------------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------- |
| Status not among the 9 statuses in PEP 1: excluded                               | 1                | [PEP 401](https://github.com/python/peps/blob/d929e607cdfded60672595f809b2ad377ab9ee26/peps/pep-0401.rst?plain=1) |
| Type not among the 3 types in PEP 1: excluded                                    | 0                | none                                                                                                              |
| `Created` header missing                                                         | 0                | none                                                                                                              |
| `Created` not in dd-mmm-yyyy format                                              | 0                | none                                                                                                              |
| Undecided Standards Track PEP without `Resolution` header (expected, kept)       | 131              | PEP 809, PEP 558                                                                                                  |
| Decided Standards Track PEP without `Resolution` header (kept, no decision link) | 227              | PEP 205, PEP 284                                                                                                  |
| `Resolution` is a link without a date (kept, no decision date)                   | 167              | PEP 825, PEP 639                                                                                                  |
| `Resolution` header in an unrecognised format                                    | 0                | none                                                                                                              |

Decisions behind the table:

- **PEP 401** has a status outside the nine defined in PEP 1, so I excluded it
  rather than guessing a status.
- **Missing `Resolution`** is only a defect for decided PEPs. Draft, Withdrawn and
  Deferred PEPs have no decision, so a missing header there is expected. I count the
  two cases separately so the expected case does not inflate the problem.
- **Link-only `Resolution`:** `Resolution` comes in two shapes, a date with a link, or
  a bare link. The bare link has no decision date, so these PEPs stay in the data but
  cannot be used for any time-to-decision figure.

**TODO**: number of Standards Track PEPs and of those with a dated `Resolution` (print both from code).

**TODO**: spot-check table (3 to 5 PEPs against the repository).

**TODO**: the number I trust least, and why.

## Part 3: Trace one change

## Part 4: Interpretation
