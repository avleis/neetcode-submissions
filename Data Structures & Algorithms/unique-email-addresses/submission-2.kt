class Solution {
    fun numUniqueEmails(emails: Array<String>): Int {
        val uniqueEmail = HashSet<String>()

        for (email in emails) {
            val (localName, domain) = email.split('@')
            val cleanName = localName
                .substringBefore('+')
                .replace(".", "")

            uniqueEmail += "$cleanName@$domain"
        }

        return uniqueEmail.size
    }
}
