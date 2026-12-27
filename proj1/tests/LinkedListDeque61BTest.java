import jh61b.utils.Reflection;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth.assertWithMessage;

/** Performs some basic linked list tests. */
public class LinkedListDeque61BTest {

    @Test
    /** In this test, we add three elements to verify that addFirst works correctly. */
    public void addFirstTestBasic() {
        Deque61B<String> lld1 = new LinkedListDeque61B<>();

        lld1.addFirst("back"); // after this call we expect: ["back"]
        lld1.addFirst("middle"); // after this call we expect: ["middle", "back"]
        lld1.addFirst("front"); // after this call we expect: ["front", "middle", "back"]

        assertThat(lld1.toList()).containsExactly("front", "middle", "back").inOrder();
    }

    // Below, you'll write your own tests for LinkedListDeque61B.

    /* ---------- Flags for add tests ---------- */
    @Test
    public void addFirstFromEmptyTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addFirst(1);
        assertThat(lld.toList()).containsExactly(1).inOrder();
    }

    @Test
    public void addLastFromEmptyTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(1);
        assertThat(lld.toList()).containsExactly(1).inOrder();
    }

    @Test
    public void addFirstNonemptyTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(2);
        lld.addFirst(1);
        assertThat(lld.toList()).containsExactly(1, 2).inOrder();
    }

    @Test
    public void addLastNonemptyTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addFirst(1);
        lld.addLast(2);
        assertThat(lld.toList()).containsExactly(1, 2).inOrder();
    }

    /* ---------- Flags for toList tests ---------- */
    @Test
    public void toListEmptyTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        assertThat(lld.toList()).isEmpty();
    }

    @Test
    public void toListNonemptyTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(1);
        lld.addLast(2);
        lld.addLast(3);
        assertThat(lld.toList()).containsExactly(1, 2, 3).inOrder();
    }

    /* ---------- Flags for add after remove tests ---------- */
    @Test
    public void addFirstAfterRemoveToEmptyTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(1);
        lld.addLast(2);
        lld.removeFirst();
        lld.removeFirst();
        assertThat(lld.toList()).isEmpty();
        lld.addFirst(3);
        assertThat(lld.toList()).containsExactly(3).inOrder();
    }

    @Test
    public void addLastAfterRemoveToEmptyTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(1);
        lld.addLast(2);
        lld.removeLast();
        lld.removeLast();
        assertThat(lld.toList()).isEmpty();
        lld.addLast(3);
        assertThat(lld.toList()).containsExactly(3).inOrder();
    }

    /* ---------- Flags for remove tests ---------- */
    @Test
    public void removeFirstTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(1);
        lld.addLast(2);
        lld.addLast(3);
        assertThat(lld.removeFirst()).isEqualTo(1);
        assertThat(lld.toList()).containsExactly(2, 3).inOrder();
    }

    @Test
    public void removeLastTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(1);
        lld.addLast(2);
        lld.addLast(3);
        assertThat(lld.removeLast()).isEqualTo(3);
        assertThat(lld.toList()).containsExactly(1, 2).inOrder();
    }

    @Test
    public void removeFirstToEmptyTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(1);
        lld.addLast(2);
        lld.addLast(3);
        assertThat(lld.removeFirst()).isEqualTo(1);
        assertThat(lld.toList()).containsExactly(2, 3).inOrder();
        assertThat(lld.removeFirst()).isEqualTo(2);
        assertThat(lld.toList()).containsExactly(3).inOrder();
        assertThat(lld.removeFirst()).isEqualTo(3);
        assertThat(lld.toList()).isEmpty();
    }

    @Test
    public void removeLastToEmptyTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(1);
        lld.addLast(2);
        lld.addLast(3);
        assertThat(lld.removeLast()).isEqualTo(3);
        assertThat(lld.toList()).containsExactly(1, 2).inOrder();
        assertThat(lld.removeLast()).isEqualTo(2);
        assertThat(lld.toList()).containsExactly(1).inOrder();
        assertThat(lld.removeLast()).isEqualTo(1);
        assertThat(lld.toList()).isEmpty();
    }

    @Test
    public void removeFirstToOneTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(1);
        lld.addLast(2);
        lld.addLast(3);
        assertThat(lld.removeFirst()).isEqualTo(1);
        assertThat(lld.toList()).containsExactly(2, 3).inOrder();
        assertThat(lld.removeFirst()).isEqualTo(2);
        assertThat(lld.toList()).containsExactly(3).inOrder();
    }

    @Test
    public void removeLastToOneTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(1);
        lld.addLast(2);
        lld.addLast(3);
        assertThat(lld.removeLast()).isEqualTo(3);
        assertThat(lld.toList()).containsExactly(1, 2).inOrder();
        assertThat(lld.removeLast()).isEqualTo(2);
        assertThat(lld.toList()).containsExactly(1).inOrder();
    }

    /* ---------- Flags for get tests ---------- */
    @Test
    public void getFirstEmptyTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        assertThat(lld.getFirst()).isNull();
    }

    @Test
    public void getLastEmptyTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        assertThat(lld.getLast()).isNull();
    }

    @Test
    public void getFirstValidTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(1);
        lld.addLast(2);
        lld.addLast(3);
        assertThat(lld.getFirst()).isEqualTo(1);
    }

    @Test
    public void getLastValidTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(1);
        lld.addLast(2);
        lld.addLast(3);
        assertThat(lld.getLast()).isEqualTo(3);
    }

    @Test
    public void getValidTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(0);
        lld.addLast(1);
        lld.addLast(2);
        assertThat(lld.get(0)).isEqualTo(0);
        assertThat(lld.get(1)).isEqualTo(1);
        assertThat(lld.get(2)).isEqualTo(2);
    }

    @Test
    public void getOobLargeTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(0);
        lld.addLast(1);
        lld.addLast(2);
        assertThat(lld.get(3)).isNull();
        assertThat(lld.get(100)).isNull();
    }

    @Test
    public void getOobNegTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(0);
        lld.addLast(1);
        lld.addLast(2);
        assertThat(lld.get(-1)).isNull();
        assertThat(lld.get(-100)).isNull();
    }

    @Test
    public void getRecursiveValidTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(0);
        lld.addLast(1);
        lld.addLast(2);
        assertThat(lld.getRecursive(0)).isEqualTo(0);
        assertThat(lld.getRecursive(1)).isEqualTo(1);
        assertThat(lld.getRecursive(2)).isEqualTo(2);
    }

    @Test
    public void getRecursiveOobLargeTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(0);
        lld.addLast(1);
        lld.addLast(2);
        assertThat(lld.getRecursive(3)).isNull();
        assertThat(lld.getRecursive(100)).isNull();
    }

    @Test
    public void getRecursiveOobNegTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(0);
        lld.addLast(1);
        lld.addLast(2);
        assertThat(lld.getRecursive(-1)).isNull();
        assertThat(lld.getRecursive(-100)).isNull();
    }

    /* ---------- Flags for size tests ---------- */
    @Test
    public void sizeTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        assertThat(lld.size()).isEqualTo(0);
        lld.addLast(1);
        lld.addLast(2);
        lld.addLast(3);
        assertThat(lld.size()).isEqualTo(3);
        lld.removeFirst();
        assertThat(lld.size()).isEqualTo(2);
    }

    @Test
    public void sizeAfterRemoveToEmptyTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(1);
        lld.addLast(2);
        lld.removeFirst();
        lld.removeFirst();
        assertThat(lld.size()).isEqualTo(0);
    }

    @Test
    public void sizeAfterRemoveFromEmptyTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        assertThat(lld.removeFirst()).isNull();
        assertThat(lld.removeLast()).isNull();
        assertThat(lld.size()).isEqualTo(0);
    }

    /* ---------- Flags for isEmpty tests ---------- */
    @Test
    public void isEmptyTrueTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        assertThat(lld.isEmpty()).isTrue();
    }

    @Test
    public void isEmptyFalseTest() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(1);
        assertThat(lld.isEmpty()).isFalse();
    }
}