import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.SwingConstants;

import com.mxgraph.layout.mxCompactTreeLayout;
import com.mxgraph.layout.hierarchical.mxHierarchicalLayout;
import com.mxgraph.model.mxGeometry;
import com.mxgraph.swing.mxGraphComponent;
import com.mxgraph.util.mxConstants;
import com.mxgraph.util.mxPoint;
import com.mxgraph.util.mxRectangle;
import com.mxgraph.view.mxGraph;
import com.mxgraph.layout.hierarchical.mxHierarchicalLayout;

public class JGraphX2 extends JFrame {

    private static final long serialVersionUID = -2707712944901661771L;
    private static final int ROOT_HEIGHT = 75;   // Taller for the main title
    private static final int CHILD_HEIGHT = 75;  // Consistent for all children
    private static final int NODE_WIDTH = 180;   // Consistent width for all

    private SimpleTreeNode<EndocrineNode> root;

    public JGraphX2() {
        super("Endocrine System Tree");
        mxGraph graph = new mxGraph();
        fillGraphFromModel(graph);
        mxGraphComponent graphComponent = new mxGraphComponent(graph);
        getContentPane().add(graphComponent);
    }

    private void fillGraphFromModel(mxGraph graph) {
        graph.setHtmlLabels(true);
        Object parent = graph.getDefaultParent();
        graph.getModel().beginUpdate();
        try {
            root = createEndocrineTree();

            // REDUCED: Width from 270 to 140, Height from 60 to 40
            Object vRoot = graph.insertVertex(parent, null, root.getData(), 80, 0, NODE_WIDTH, ROOT_HEIGHT,
                    getStyleForCategory(root.getData().getCategory()));

            createGraphPoints(graph, parent, vRoot, root);

            mxHierarchicalLayout layout = new mxHierarchicalLayout(graph);
            // REDUCED: Tighten the gap between parent/child and siblings
            layout.setIntraCellSpacing(20.0);
            layout.setInterRankCellSpacing(30.0);

            layout.execute(parent);
            graph.getView().setTranslate(new mxPoint(30, 30));
        } finally {
            graph.getModel().endUpdate();
        }
    }

    public void createGraphPoints(mxGraph graph, Object parent, Object vParent, SimpleTreeNode<EndocrineNode> parentNode) {
        for (SimpleTreeNode<EndocrineNode> child : parentNode.getChildren()) {
            EndocrineNode data = child.getData();

            // Calculate dynamic height based on text length
            int dynamicHeight = calculateHeight(data.getName(), data.getFunction());

            Object vChild = graph.insertVertex(
                    parent, null, data, 0, 0,
                    160,            // Fixed Width
                    CHILD_HEIGHT,  // Dynamic Height
                    getStyleForCategory(data.getCategory())
            );

            graph.insertEdge(parent, null, "", vParent, vChild);
            if (child.childCount() > 0) createGraphPoints(graph, parent, vChild, child);
        }
    }

    private String getStyleForCategory(String category) {
        String cat = (category == null) ? "" : category.toLowerCase();

        // REDUCED: Added fontSize=10; and narrowed the overall footprint
        String color = switch (cat) {
            case "system" -> "lightyellow";
            case "category" -> "lightblue";
            case "gland", "gland group" -> "lightgreen";
            case "organ" -> "lightpink";
            case "sub-gland" -> "orange";
            default -> "white";
        };

        return "rounded=true;fillColor=" + color + ";fontColor=black;fontSize=10;margin=2;";
    }

    private int calculateHeight(String name, String function) {
        int baseHeight = 30; // Height for name and category
        if (function == null || function.isEmpty()) {
            return baseHeight + 10;
        }

        // Estimate characters per line (approx 20-25 for width 140 at fontSize 10)
        int charsPerLine = 22;
        int functionLines = (int) Math.ceil((double) function.length() / charsPerLine);

        // Each line adds roughly 12-15 pixels
        return baseHeight + (functionLines * 14);
    }

    // ---------- ENDOCRINE SYSTEM TREE MODEL ----------

    public  SimpleTreeNode<EndocrineNode> createEndocrineTree() {

        SimpleTreeNode<EndocrineNode> root =
                new SimpleTreeNode<>(new EndocrineNode(
                        "Endocrine System",
                        "System",
                        "Network of glands and organs that produce hormones."
                ));

        SimpleTreeNode<EndocrineNode> centralControl =
                new SimpleTreeNode<>(new EndocrineNode(
                        "Central Control",
                        "Category",
                        "Brain structures that coordinate hormone release."
                ));

        SimpleTreeNode<EndocrineNode> pituitaryControlled =
                new SimpleTreeNode<>(new EndocrineNode(
                        "Pituitary-Controlled Glands",
                        "Category",
                        "Glands directed by the pituitary gland."
                ));

        SimpleTreeNode<EndocrineNode> independentOrgans =
                new SimpleTreeNode<>(new EndocrineNode(
                        "Endocrine Organs",
                        "Category",
                        "Organs with important hormone functions."
                ));

        root.addChild(centralControl);
        root.addChild(pituitaryControlled);
        root.addChild(independentOrgans);

        // Central control branch
        SimpleTreeNode<EndocrineNode> hypothalamus =
                new SimpleTreeNode<>(new EndocrineNode(
                        "Hypothalamus",
                        "Gland",
                        "Links nervous system\n and endocrine system."
                ));

        SimpleTreeNode<EndocrineNode> pituitary =
                new SimpleTreeNode<>(new EndocrineNode(
                        "Pituitary Gland",
                        "Gland",
                        "Master gland that directs\n other glands."
                ));

        centralControl.addChild(hypothalamus);
        centralControl.addChild(pituitary);

        SimpleTreeNode<EndocrineNode> anteriorPituitary =
                new SimpleTreeNode<>(new EndocrineNode(
                        "Anterior Pituitary",
                        "Sub-gland",
                        "Produces GH, TSH, ACTH and others."
                ));

        SimpleTreeNode<EndocrineNode> posteriorPituitary =
                new SimpleTreeNode<>(new EndocrineNode(
                        "Posterior Pituitary",
                        "Sub-gland",
                        "Releases oxytocin and ADH."
                ));

        pituitary.addChild(anteriorPituitary);
        pituitary.addChild(posteriorPituitary);

        // Pituitary-controlled glands
        SimpleTreeNode<EndocrineNode> thyroid =
                new SimpleTreeNode<>(new EndocrineNode(
                        "Thyroid Gland",
                        "Gland",
                        "Controls metabolism."
                ));

        SimpleTreeNode<EndocrineNode> parathyroid =
                new SimpleTreeNode<>(new EndocrineNode(
                        "Parathyroid Glands",
                        "Gland",
                        "Regulate calcium levels."
                ));

        SimpleTreeNode<EndocrineNode> adrenals =
                new SimpleTreeNode<>(new EndocrineNode(
                        "Adrenal Glands",
                        "Gland",
                        "Help respond to stress and regulate metabolism."
                ));

        SimpleTreeNode<EndocrineNode> gonads =
                new SimpleTreeNode<>(new EndocrineNode(
                        "Gonads",
                        "Gland Group",
                        "Produce sex hormones."
                ));

        pituitaryControlled.addChild(thyroid);
        pituitaryControlled.addChild(parathyroid);
        pituitaryControlled.addChild(adrenals);
        pituitaryControlled.addChild(gonads);

        adrenals.addChild(new SimpleTreeNode<>(new EndocrineNode(
                "Adrenal Cortex",
                "Sub-gland",
                "Produces cortisol and aldosterone."
        )));
        adrenals.addChild(new SimpleTreeNode<>(new EndocrineNode(
                "Adrenal Medulla",
                "Sub-gland",
                "Produces adrenaline and noradrenaline."
        )));

        gonads.addChild(new SimpleTreeNode<>(new EndocrineNode(
                "Ovaries",
                "Gland",
                "Produce estrogen and progesterone."
        )));
        gonads.addChild(new SimpleTreeNode<>(new EndocrineNode(
                "Testes",
                "Gland",
                "Produce testosterone."
        )));

        // Independent endocrine organs
        independentOrgans.addChild(new SimpleTreeNode<>(new EndocrineNode(
                "Pancreas",
                "Organ",
                "Regulates blood sugar with insulin and glucagon."
        )));
        independentOrgans.addChild(new SimpleTreeNode<>(new EndocrineNode(
                "Pineal Gland",
                "Gland",
                "Produces melatonin for sleep cycles."
        )));
        independentOrgans.addChild(new SimpleTreeNode<>(new EndocrineNode(
                "Kidneys",
                "Organ",
                "Produce hormones like erythropoietin and renin."
        )));
        independentOrgans.addChild(new SimpleTreeNode<>(new EndocrineNode(
                "Liver",
                "Organ",
                "Produces several hormones and binding proteins."
        )));

        return root;
    }

    public static void main(String[] args) {
        JGraphX2 frame = new JGraphX2();

        // Print the text version to the console
        if (frame.root != null) {
            System.out.println("Endocrine System Hierarchy View:");
            System.out.println("===============================");
            frame.root.printTree("", true);
        }

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // REDUCED: Window width from 3000 to 1200 since the graph is now more compact
        frame.setSize(1850, 500);
        frame.setVisible(true);
    }
}