# Bayesian Network Structure Learning in Java

This is an unfinished Java project I worked on intermittently from **April 2016 to April 2017** while trying to understand Bayesian-network structure learning from the inside.

I was reading about Bayesian networks and looking through **Weka's** implementation at the time. while working on this project. Inspired by Weka, I tried to write some of the pieces myself: graph classes, discrete data handling, outcome counting, frequency tables, scoring, and eventually a genetic search over candidate network structures. A few utility routines did come from other sources: lnGamma.java was taken from **OpenMarkov** with its original license header, and some experimental helper code was taken from Stack Overflow/Rosetta Code with attribution in the source.

The project never became a finished learner, but the surviving snapshots show a fairly clear progression from basic graph code to a first attempt at BDeu-style scoring and cycle repair.

## How the project developed

### April 2016: graph and data structures

The earliest surviving snapshot, dated **April 15, 2016**, is mostly infrastructure.

I had classes for:

- `Node`
- `Edge`
- `Network`
- `BayesianNetwork`
- `Data`
- `Outcome`
- `Event`
- `FreqTable`

At this point I was still working out the basic representation: how to store a directed network, how to load discrete data from CSV, how to represent outcomes, and how to count observations.

By **April 22, 2016**, the code had grown quite a bit. I added `OutcomeTree`, expanded the frequency-table code, and started working with combinations of parent states. This was the point where the practical difficulty of Bayesian-network scoring became much clearer to me: before you can score a node with a given parent set, you need a reliable way to enumerate all parent configurations and count the corresponding cases in the data.

## January 2017: a larger rewrite

When I returned to the project in January 2017, I reorganized the code.

The original structure was roughly:

```text
Network
└── BayesianNetwork
```

and became:

```text
DirectedGraph
└── DAG
    └── BayesianNetwork
```

The data side also became more explicit, with classes such as:

```text
Database
Variable
Outcome
Event
FreqTable
CPT
DPDF
```

Most of the January work was about making the discrete database useful enough for BN calculations. I added and revised code for:

- event parsing and matching
- adding and deleting observations
- counting events and event intersections
- maintaining unique outcomes
- generating state combinations
- building frequency tables
- handling empty row/column cases and totals

A lot of this was me discovering that the "structure learner" itself was only one part of the problem. Much of the work was really about building the sufficient-statistics machinery needed to evaluate candidate structures.

## April 2017: scoring and genetic search

The last group of snapshots, from **April 29-30, 2017**, is where the project finally starts to look like the structure learner I had originally imagined.

New classes appear:

```text
BNBayesianScorer
GAforBN
Probability
lnGamma
ChromosomeBN
```

`BNBayesianScorer` was my attempt to score candidate networks using a Bayesian score based on discrete counts. The code uses log-gamma calculations and the frequency-table machinery built earlier, moving toward a **BDe/BDeu-style score**.

I also started representing candidate network structures as chromosomes. For each pair of variables, a small gene could encode something like:

```text
0  no edge
1  i -> j
2  j -> i
```

That gave me a compact representation that a genetic algorithm could mutate and recombine.

The rough idea had become:

```text
chromosome
    ↓
decode candidate graph
    ↓
check whether it is acyclic
    ↓
repair if necessary
    ↓
score the resulting Bayesian network
    ↓
continue the genetic search
```

## Cycle repair and mutual information

One of the main problems with the genetic representation was that random or mutated chromosomes could easily produce cycles.

The final snapshots show me experimenting with a repair strategy. Instead of simply deleting an arbitrary edge from a cyclic candidate, I started using **mutual information** as a heuristic for deciding which edge to remove.

The idea was simple: if a candidate graph contained cycles, estimate the pairwise mutual information associated with the active edges and remove a relatively weak edge, then test again until the graph became acyclic.

That part remained unfinished, but it was the last clear direction in the surviving code.

## Weka

Weka was an important reference while I was learning how Bayesian-network software was organized.

I did **not** build this project by importing or wrapping Weka classes, and the surviving source does not use `weka.*` imports. The architecture I ended up with is also quite different from Weka's own BN implementation.

Weka used its own framework around classes such as `Instances`, `ParentSet`, estimators, and separate search-algorithm classes. My code evolved around my own `DirectedGraph`, `DAG`, `Database`, `FreqTable`, `BNBayesianScorer`, `GAforBN`, and related classes.

So the fairest description is that I **studied Weka while trying to reimplement the underlying ideas myself**.

There is one small exception worth recording for provenance: while working on Cartesian products of discrete variable states, I experimented with a helper routine from a Stack Overflow answer. A copy of that routine survives inside a comment in some historical snapshots. It was not Weka code, and it was not the basis of the overall design.

## Why the Git history starts in 2016

This project was not originally maintained in Git.

In 2026 I recovered a set of old source archives with timestamps ranging from **April 2016 to April 2017**. I reconstructed the repository history from those snapshots so that the sequence of changes would be easier to inspect.

The commit dates match the dates of the surviving source snapshots. The commit titles and descriptions were written during the reconstruction by comparing the actual deltas between snapshots; they are not original 2016-2017 commit messages.

There is one oddity in the recovered material: the full snapshot dated **April 26, 2017** is byte-for-byte identical to the full snapshot from **January 4, 2017 at 12:34 AM**. In the reconstructed history it therefore looks like a return to that earlier source state after the intervening January changes.

More detail is in [`HISTORY_PROVENANCE.md`](HISTORY_PROVENANCE.md).

## Status

The code is preserved as I left it. Some snapshots compile, later ones do not, and there are unfinished methods and bugs.

I have deliberately not cleaned up the historical Java source to make it look more complete than it was.

What interests me most about the project now is the progression in the history: I started out thinking mostly about graphs and CPTs, then gradually ran into the real structure-learning problems — state enumeration, sufficient statistics, scoring, constrained graph search, and DAG repair.

That was the useful part of the exercise.

## Author

**James Matthew Miraflor**

Original work: **2016-2017**  
Repository reconstruction: **2026**
