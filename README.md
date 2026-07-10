# `Simple Java Blockchain`

A basic Blockchain implementation built from scratch in Java to demonstrate cryptographic blocks linking, Proof of Work (mining) and chain integrity validation.

## Key Features

* **SHA-256 Hashing:** Every block generates its own unique signature combining its data, previous hash, timestamp, and nonce.
* **Proof of Work (Mining):** A difficulty target setup that forces the system to find a specific number of leading zeros in the hash before appending to the chain.
* **Tamper Detection:** Built-in automated validation loop (`isChainValid`) to test if any block data was modified post-mining.

## Tech Stack

* **Language:** Java 11
* **Build Tool:** Apache Maven
* **Dependencies:** Google GSON (for JSON formatting)

## Logic Flow

```text
Create Block ➔ Link previousHash ➔ Mine (Nonce search) ➔ Validate Chain ➔ Detection Alert
Mining block 1... 
Block Mined!!! : 000003b5480eae4dcc31ffacb591207efe7e829c63c6d0760dba75208579b0f5
Mining block 2... 
Block Mined!!! : 00000cce41a8d16437ca71de1ff290dbc963e2d0004b136043be93a53ddcbd5d
Mining block 3... 
Block Mined!!! : 00000edc074abdeaadb9f2f0e5343008a9c4c8214d3aedb600b3edd1efbb6dfd

Is Blockchain Valid? true

--- STARTING TAMPERING ATTACK ---
(!) SECURITY ALERT: Current Hash is invalid (Data was tampered)!
Is Blockchain Valid after the attack? false

Final State of the Blockchain:
[
  {
    "hash": "000003b5480eae4dcc31ffacb591207efe7e829c63c6d0760dba75208579b0f5",
    "previousHash": "0",
    "data": "Initial Transaction",
    "timeStamp": 1772719881413,
    "nonce": 1830904
  },
  {
    "hash": "00000cce41a8d16437ca71de1ff290dbc963e2d0004b136043be93a53ddcbd5d",
    "previousHash": "000003b5480eae4dcc31ffacb591207efe7e829c63c6d0760dba75208579b0f5",
    "data": "Hacker: Change transaction to $1,000,000",
    "timeStamp": 1772719886296,
    "nonce": 1097257
  },
  {
    "hash": "00000edc074abdeaadb9f2f0e5343008a9c4c8214d3aedb600b3edd1efbb6dfd",
    "previousHash": "00000cce41a8d16437ca71de1ff290dbc963e2d0004b136043be93a53ddcbd5d",
    "data": "Third Transaction",
    "timeStamp": 1772719888272,
    "nonce": 945901
  }
]