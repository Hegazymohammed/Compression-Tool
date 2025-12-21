package org.example.huffmanTree;

public class HuffInternalNode implements HuffBaseNode{
    private int weight;
    private final HuffBaseNode left;
    private final HuffBaseNode right;
   public HuffInternalNode(HuffBaseNode left, HuffBaseNode right,int weight) {
        this.left = left;
        this.right = right;
        this.weight=weight;
    }

    public HuffBaseNode left(){
        return left;
    }

   public HuffBaseNode right(){
        return right;
    }
    @Override
    public boolean isLeaf() {
        return false;
    }

    @Override
    public int weight() {
        return weight;
    }

    @Override
    public String toString() {
        return "HuffInternalNode{" +
                "weight=" + weight +
                ", left=" + left +
                ", right=" + right +
                '}';
    }
}
