/**
 * If an object is pointing to an array and is then made to point to something else, the memory of the array stays as Garbage.
 * Garbage Collector comes and collects such memory which are not being referred by anyone
 * But GC doesn't always come for each memory/each method etc
 * It only cleans on it's own will i.e. it occurs sporadically
 * System.gc() can only request it to clean, it's not guaranteed that it will be called

 * If an object was pointing to a file and now it's pointing to someone else, the file will be closed abruptly when gc cleans it
 * Abrupt termination can cause harm to files
 * So GC gives the programmer a chance when it is just about to be reclaimed i.e. finalize() method
 * We should write code we need to perform before the object is destroyed
 * Java will call finalize() before GC reclaims
 * finalize() is made private as it shouldn't be allowed to access outside of the class
 */

class FinalizeDemo {
	int a;

	void method() {
		// Open File
		// Perform operations
	}

	private void fianlize() {
		// finalization code
	}
}