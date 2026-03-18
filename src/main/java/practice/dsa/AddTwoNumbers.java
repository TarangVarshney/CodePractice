package practice.dsa;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class AddTwoNumbers {
    public static void main(String[] args) {
        ListNode l1 = new ListNode(9);
        ListNode l2 = new ListNode(1,
            new ListNode(9,
                new ListNode(9,
                    new ListNode(9,
                        new ListNode(9,
                            new ListNode(9,
                                new ListNode(9,
                                    new ListNode(9,
                                        new ListNode(9,
                                            new ListNode(9)
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            )
        );
        ListNode result = addTwoNumbers(l1, l2);
        System.out.println(result.val+" "+result.next.val+" "+result.next.next.val);
    }

    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        List<Integer> list1 = new ArrayList<>();
        ListNode current1 = l1;
        while(current1 != null){
            list1.add(current1.val);
            current1 = current1.next;
        }
        StringBuilder sb1 = new StringBuilder();
        for(int i = list1.size(); i>0; i--){
            sb1.append(list1.get(i-1));
        }
        BigInteger num1 = new BigInteger(sb1.toString());

        List<Integer> list2 = new ArrayList<>();
        ListNode current2 = l2;
        while(current2 != null){
            list2.add(current2.val);
            current2 = current2.next;
        }
        StringBuilder sb2 = new StringBuilder();
        for(int i = list2.size(); i>0; i--){
            sb2.append(list2.get(i-1));
        }
        BigInteger num2 = new BigInteger(sb2.toString());

        BigInteger result = num1.add(num2);

        if(result.equals(BigInteger.ZERO)){
            return new ListNode(0);
        }

        ListNode head = null;
        ListNode tail = null;
        String resultStr = result.toString();
        for(int i = resultStr.length() - 1; i >= 0; i--) {
            int digit = resultStr.charAt(i) - '0';
            ListNode newNode = new ListNode(digit);
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }
        return head;
    }
}
