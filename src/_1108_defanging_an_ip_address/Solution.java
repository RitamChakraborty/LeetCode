package _1108_defanging_an_ip_address;

/**
 * String: Use regex
 * Time: O(N)
 * Space: O(1)
 */
class Solution {
    public String defangIPaddr(String address) {
        return address.replaceAll("\\.", "[.]");
    }
}
