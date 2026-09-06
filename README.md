# Bayesian Network Structure Learning in Java

An unfinished Java experiment in Bayesian network structure learning, developed intermittently between **April 2016 and April 2017**.

This repository preserves my attempt to understand Bayesian-network structure learning deeply enough to build the machinery myself. I began by studying Bayesian networks and looking at how they were implemented in **Weka**, then tried to reconstruct the necessary graph, data, probability, scoring, and search components using my own abstractions.

The intended endpoint was a **score-based Bayesian-network structure learner using a genetic algorithm**. The project was never completed, but the surviving snapshots show the idea developing from basic graph primitives into BDeu scoring, chromosome-based representations of candidate DAGs, cycle repair, and finally an experiment with mutual-information-guided repair.

This is an **archival repository**, not a maintained or production-ready Bayesian-network library.

---

## What I was trying to build

The basic problem was:

> Given a discrete dataset, search over possible directed acyclic graphs and find a Bayesian-network structure that scores well against the data.

I initially underestimated how much infrastructure was required before the actual search algorithm could be written.

A structure learner needs more than a graph:

- a representation of variables and their discrete outcomes;
- a representation of directed edges and parent sets;
- acyclicity checking;
- a way to query the data for joint events;
- contingency or frequency tables;
- conditional probability machinery;
- a network scoring function;
- a representation of candidate structures;
- search operators;
- and a mechanism for ensuring that candidate graphs remain valid DAGs.

Much of this repository records me discovering those requirements one by one.

---

## Development trajectory

The Git history has been reconstructed from surviving dated source snapshots. The sequence below reflects the actual evolution visible in those snapshots.

### April 15, 2016 — graph and data prototype

The earliest surviving version was small and fairly direct.

I implemented my own basic:

- `Node`
- `Edge`
- `Network`
- `BayesianNetwork`
- `Data`
- `Outcome`
- `Event`
- `FreqTable`

The focus at this point was mostly representational:

1. read discrete data from CSV;
2. represent nodes and directed edges;
3. query parents and children;
4. represent variable outcomes;
5. begin counting observations;
6. eventually use those counts to construct Bayesian-network probability tables.

The code was still closer to a collection of experimental data structures than to a structure learner.

---

### April 22, 2016 — outcomes, combinations, and frequency tables

The next surviving snapshot shows a substantial expansion.

I added `OutcomeTree` and developed more machinery for:

- collecting unique outcomes;
- sorting and deduplicating them;
- counting outcomes in the dataset;
- examining parent configurations;
- generating combinations of parent states;
- constructing frequency tables;
- and beginning a conditional-probability-table representation.

This was the point where I was starting to confront one of the central computational problems in discrete Bayesian networks:

> For a node and a proposed set of parents, how do I efficiently enumerate parent configurations and obtain the corresponding counts from the data?

The test code also became more specific to Bayesian networks, including experiments using a small coral dataset/network.

---

## January 2017 — redesigning the underlying abstractions

When I returned to the project in January 2017, I substantially reorganized it.

The original

```text
Network
└── BayesianNetwork
