package org.example;

import java.util.Date;

/**
 * Created by Jeicy Ellen
 * Represents a single block in the blockchain.
 */
public class Block {

    public String hash;
    public String previousHash;
    private String data; // Our message or transaction data
    private long timeStamp;
    private int nonce;

    public Block(String data, String previousHash) {
        this.data = data;
        this.previousHash = previousHash;
        this.timeStamp = new Date().getTime();
        this.hash = calculateHash();
    }

    public String calculateHash() {
        return StringUtil.applySha256(
                previousHash +
                        Long.toString(timeStamp) +
                        Integer.toString(nonce) +
                        data
        );
    }

    public void mineBlock(int difficulty) {
        String target = new String(new char[difficulty]).replace('\0', '0');
        while(!hash.substring(0, difficulty).equals(target)) {
            nonce ++;
            hash = calculateHash();
        }
        System.out.println("Block Mined!!! : " + hash);
    }

    // This method allows us to change data to simulate an attack
    public void setData(String newData) {
        this.data = newData;
        // Notice: We are NOT updating the hash here!
        // This is how we prove the chain breaks when data is tampered with.
    }
}