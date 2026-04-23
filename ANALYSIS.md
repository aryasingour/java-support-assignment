# Task 2 — ConcurrentModificationException Analysis

## Q1: What is the exact cause?

A ConcurrentModificationException occurs when a collection is modified while 
it is being iterated using a for-each loop or an iterator (except through the iterator’s own remove method).

Java collections follow a fail-fast mechanism, meaning they detect such changes 
during iteration and throw this exception to prevent inconsistent behavior.

## Q2: Code pattern that most likely triggered this at line 142

    for (Transaction t : transactions) {
        if (shouldFilter(t)) {
            transactions.remove(t);  // BUG: modifying list during for-each
        }
    }

This happens because the list is being directly modified while 
it is being iterated over.

Another possible reason could be concurrent modification by another thread, 
but the most common cause is removal inside a for-each loop.

## Q3: Minimal fix

Option A — removeIf (one line, cleanest):
transactions.removeIf(t -> shouldFilter(t));

Option B — Iterator.remove():
Iterator<Transaction> it = transactions.iterator();
while (it.hasNext()) {
if (shouldFilter(it.next())) {
it.remove();
}
}