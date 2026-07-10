package org.example;

import java.util.ArrayList;
import com.google.gson.GsonBuilder;

/**
 * Created by Jeicy Ellen
 */
public class Main {

    public static ArrayList<Block> blockchain = new ArrayList<Block>();
    public static int difficulty = 5;

    public static void main(String[] args) {

        // --- PHASE 1: BUILDING THE CHAIN ---
        System.out.println("Mining block 1... ");
        addBlock(new Block("Initial Transaction", "0"));

        System.out.println("Mining block 2... ");
        addBlock(new Block("Second Transaction", blockchain.get(blockchain.size()-1).hash));

        System.out.println("Mining block 3... ");
        addBlock(new Block("Third Transaction", blockchain.get(blockchain.size()-1).hash));

        System.out.println("\nIs Blockchain Valid? " + isChainValid());

        // --- PHASE 2: THE ATTACK SIMULATION ---
        System.out.println("\n--- STARTING TAMPERING ATTACK ---");
        // An attacker tries to change the data of the second block (index 1)
        blockchain.get(1).setData("Hacker: Change transaction to $1,000,000");

        // Let's check if our security system detects it
        System.out.println("Is Blockchain Valid after the attack? " + isChainValid());

        // Output the result as JSON
        String blockchainJson = new GsonBuilder().setPrettyPrinting().create().toJson(blockchain);
        System.out.println("\nFinal State of the Blockchain:");
        System.out.println(blockchainJson);
    }

    public static void addBlock(Block newBlock) {
        newBlock.mineBlock(difficulty);
        blockchain.add(newBlock);
    }

    public static Boolean isChainValid() {
        Block currentBlock;
        Block previousBlock;
        String hashTarget = new String(new char[difficulty]).replace('\0', '0');

        for(int i=1; i < blockchain.size(); i++) {
            currentBlock = blockchain.get(i);
            previousBlock = blockchain.get(i-1);

            // Check if the current hash is still valid for the data it contains
            if(!currentBlock.hash.equals(currentBlock.calculateHash()) ){
                System.out.println("(!) SECURITY ALERT: Current Hash is invalid (Data was tampered)!");
                return false;
            }
            // Check if the link to the previous block is still correct
            if(!previousBlock.hash.equals(currentBlock.previousHash) ) {
                System.out.println("(!) SECURITY ALERT: Chain link is broken (Previous hash mismatch)!");
                return false;
            }
            // Check if the block was officially mined
            if(!currentBlock.hash.substring(0, difficulty).equals(hashTarget)) {
                System.out.println("(!) SECURITY ALERT: Block was not properly mined!");
                return false;
            }
        }
        return true;
    }
}