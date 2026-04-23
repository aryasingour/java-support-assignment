package org.assignment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

public class DocumentValidator {

    // FIX (setup): declared SLF4J logger — replaces e.printStackTrace()
    private static final Logger logger =
            LoggerFactory.getLogger(DocumentValidator.class);

    public ValidationResult validate(Document doc) {
        try {
            if (doc == null) {
                throw new IllegalArgumentException("Document is null");
            }

            String content = doc.extractContent();
            if (content.isEmpty()) {
                throw new IllegalArgumentException("Empty content");
            }

            return runValidationRules(content);

        } catch (IllegalArgumentException e) {
            // FIX issue 1: log at WARN level — replaces e.printStackTrace()
            // which flooded logs with stack traces for routine failures
            logger.warn("Validation failed — expected: {}", e.getMessage());

            // FIX issue 2: return failed ValidationResult instead of null
            // returning null forced callers to null-check and caused NPE
            return ValidationResult.failure(e.getMessage());

        } catch (Exception e) {
            // Unexpected error — log at ERROR with full stack trace
            logger.error("Unexpected error during validation", e);
            return ValidationResult.failure("Unexpected error");
        }
    }

    public void validateBatch(List<Document> docs) {
        for (Document doc : docs) {
            try {
                ValidationResult r = validate(doc);

                // FIX issue 3: added null check before r.isValid()
                // validate() returned null on error, causing NullPointerException
                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {
                // FIX issue 4: replaced empty catch with logger.warn()
                // silent catch was swallowing all exceptions invisibly
                logger.warn("Batch validation failed for document: {}", doc, e);
            }
        }
    }

    private ValidationResult runValidationRules(String content) {
        return ValidationResult.success(); // existing logic — not changed
    }

    private void saveResult(ValidationResult r) {
        // existing logic — not changed
    }
}
