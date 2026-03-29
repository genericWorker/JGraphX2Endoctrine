import java.util.*;

public class SimpleTreeNode<T> {
    private T data = null;
    private List<SimpleTreeNode<T>> children = new ArrayList<>();
    private SimpleTreeNode<T> parent = null;

    public SimpleTreeNode(T data) {
        this.data = data;
    }

    public void addChild(SimpleTreeNode<T> child) {
        child.setParent(this);
        this.children.add(child);
    }

    public void addChild(T data) {
        SimpleTreeNode<T> newChild = new SimpleTreeNode<>(data);
        this.addChild(newChild);
    }

    public void addChildren(List<SimpleTreeNode<T>> children) {
        for (SimpleTreeNode<T> t : children) {
            t.setParent(this);
        }
        this.children.addAll(children);
    }

    public List<SimpleTreeNode<T>> getChildren() {
        return children;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    private void setParent(SimpleTreeNode<T> parent) {
        this.parent = parent;
    }

    public SimpleTreeNode<T> getParent() {
        return parent;
    }

    public String getParents(SimpleTreeNode<T> node) {
        Deque<SimpleTreeNode<T>> stack = new LinkedList<>();
        String path = "";
        SimpleTreeNode<T> parentNode = node.getParent();
        while (parentNode != null) {
            stack.push(parentNode);
            parentNode = parentNode.getParent();
        }
        Iterator<SimpleTreeNode<T>> itr = stack.iterator();
        while (itr.hasNext()) {
            path = path + itr.next().data + ":";
        }
        return path;
    }

    public int childCount() {
        return getChildren().size();
    }

    //  Recursive methods to print multi-level tree
    public void printChildren(SimpleTreeNode<T> node) {
        if (node.parent != null) {
            if (node.children.size() == 0) {
                System.out.println(node.getParents(node) + node.data);
            } else {
                for (SimpleTreeNode<T> child : node.getChildren()) {
                    System.out.println(node.getParents(child) + child.data);
                    for (SimpleTreeNode<T> childOfChild : child.getChildren()) {
                        printChildren(childOfChild);
                    }
                }
            }
        }
    }

    public void printTree(String indent, boolean isLast) {
        String marker = isLast ? "└── " : "├── ";

        // Check if data is an EndocrineNode to use the simple string
        Object data = this.getData();
        String displayText;
        if (data instanceof EndocrineNode) {
            displayText = ((EndocrineNode) data).toSimpleString();
        } else {
            displayText = data.toString();
        }

        System.out.println(indent + marker + displayText);

        String childIndent = indent + (isLast ? "    " : "│   ");
        for (int i = 0; i < getChildren().size(); i++) {
            getChildren().get(i).printTree(childIndent, i == getChildren().size() - 1);
        }
    }

    // ---------- main: prints the textual tree ----------
}