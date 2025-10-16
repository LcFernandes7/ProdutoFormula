package br.com.projetoformula;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

public abstract class TreeNode {
    private String value;
    private List<TreeNode> children;

    public TreeNode() {
        this.value = value;
        this.children = new ArrayList<>();
    }

    public void addChild(TreeNode child) {
        children.add(child);
    }

    public String getValue() {
        return value;
    }

    public List<TreeNode> getChildren() {
        return children;
    }

    public abstract TreeNode getChildAt(int childIndex);

    public abstract int getChildCount();

    public abstract TreeNode getParent();

    public abstract int getIndex(TreeNode node);

    public abstract boolean getAllowsChildren();

    public abstract boolean isLeaf();

    public abstract Enumeration<? extends TreeNode> children();
}
