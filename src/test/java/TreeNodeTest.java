import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class TreeNodeTest {
    private TreeNode<String, Integer> root;

    @BeforeEach
    void setUp() {
        root = null;
    }
    @Test
    void testPutTree_SingleLeftChild() {
        root = root.putTree(root, "key2", 200, 2); // корень
        root = root.putTree(root, "key1", 100, 1); // левый потомок

        assertEquals("key2", root.getKey());
        assertNotNull(root.left);
        assertEquals("key1", root.left.getKey());
        assertEquals(root, root.left.parent);
    }

    @Test
    void testPutTree_SingleRightChild() {
        root = root.putTree(root, "key1", 100, 1); // корень
        root = root.putTree(root, "key2", 200, 2); // правый потомок

        assertEquals("key1", root.getKey());
        assertNotNull(root.right);
        assertEquals("key2", root.right.getKey());
        assertEquals(root, root.right.parent);
    }
    @Test
    void testGetTree_RootElement() {
        root = root.putTree(root, "key1", 100, 1);

        TreeNode<String, Integer> result = root.getTree(root, "key1", 1);
        assertNotNull(result);
        assertEquals("key1", result.getKey());
        assertEquals(Integer.valueOf(100), result.getValue());
    }

    @Test
    void testGetTree_LeftChild() {
        root = root.putTree(root, "key2", 200, 2);
        root = root.putTree(root, "key1", 100, 1);

        TreeNode<String, Integer> result = root.getTree(root, "key1", 1);
        assertNotNull(result);
        assertEquals("key1", result.getKey());
    }

    @Test
    void testGetTree_RightChild() {
        root = root.putTree(root, "key1", 100, 1);
        root = root.putTree(root, "key2", 200, 2);

        TreeNode<String, Integer> result = root.getTree(root, "key2", 2);
        assertNotNull(result);
        assertEquals("key2", result.getKey());
    }

    @Test
    void testGetTree_NonExistentKey() {
        root = root.putTree(root, "key1", 100, 1);

        TreeNode<String, Integer> result = root.getTree(root, "key2", 2);
        assertNull(result);
    }
    @Test
    void testRemoveTree_NodeWithOneChild() {
        root = root.putTree(root, "key2", 200, 2);
        root = root.putTree(root, "key1", 100, 1);
        root = root.putTree(root, "key0", 50, 0); // у key1 есть левый потомок

        root = root.removeTree(root, "key1", 1);

        assertNotNull(root);
        assertEquals("key2", root.getKey());
        assertEquals("key0", root.left.getKey()); // key0 стал левым потомком root
    }

    @Test
    void testRemoveTree_NodeWithTwoChildren() {
        root = root.putTree(root, "key5", 500, 5);
        root = root.putTree(root, "key3", 300, 3);
        root = root.putTree(root, "key7", 700, 7);
        root = root.putTree(root, "key2", 200, 2);
        root = root.putTree(root, "key4", 400, 4);

        root = root.removeTree(root, "key3", 3);

        assertNotNull(root);
        assertEquals("key5", root.getKey());
        assertEquals("key4", root.left.getKey()); // successor заменил удалённый узел
        assertEquals(Integer.valueOf(400), root.left.getValue());
    }
}