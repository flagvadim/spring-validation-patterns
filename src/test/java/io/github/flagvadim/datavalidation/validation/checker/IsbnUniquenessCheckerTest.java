package io.github.flagvadim.datavalidation.validation.checker;

import io.github.flagvadim.datavalidation.exception.duplicate.DuplicateIsbnException;
import io.github.flagvadim.datavalidation.repository.BookRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.MessageSource;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ISBN Uniqueness Checker Tests")
class IsbnUniquenessCheckerTest {
    
    @Mock
    private BookRepository bookRepository;
    
    @Mock
    private MessageSource messageSource;
    
    @InjectMocks
    private IsbnUniquenessChecker checker;
    
    @Test
    @DisplayName("Should throw exception when ISBN exists on create")
    void testValidateForCreate_IsbnExists() {
        // Arrange
        String isbn = "978-3-16-148410-0";
        when(bookRepository.existsByIsbn(isbn)).thenReturn(true);
        when(messageSource.getMessage(anyString(), any(), any()))
            .thenReturn("ISBN already exists");
        
        // Act & Assert
        assertThrows(DuplicateIsbnException.class, 
            () -> checker.validateForCreate(isbn));
        
        verify(bookRepository).existsByIsbn(isbn);
    }
    
    @Test
    @DisplayName("Should not throw exception when ISBN does not exist on create")
    void testValidateForCreate_IsbnNotExists() {
        // Arrange
        String isbn = "978-0-306-40615-7";
        when(bookRepository.existsByIsbn(isbn)).thenReturn(false);
        
        // Act & Assert
        assertDoesNotThrow(() -> checker.validateForCreate(isbn));
        
        verify(bookRepository).existsByIsbn(isbn);
    }
    
    @Test
    @DisplayName("Should not check when ISBN unchanged on update")
    void testValidateForUpdate_IsbnUnchanged() {
        // Arrange
        String isbn = "978-3-16-148410-0";
        Long bookId = 1L;
        
        // Act & Assert
        assertDoesNotThrow(() -> checker.validateForUpdate(isbn, isbn, bookId));
        
        // Verify repository was never called
        verifyNoInteractions(bookRepository);
    }
    
    @Test
    @DisplayName("Should not throw exception when ISBN changed to new value on update")
    void testValidateForUpdate_IsbnChangedToNew() {
        // Arrange
        String newIsbn = "978-0-306-40615-7";
        String currentIsbn = "978-3-16-148410-0";
        Long bookId = 1L;
        when(bookRepository.existsByIsbnAndIdNot(newIsbn, bookId)).thenReturn(false);
        
        // Act & Assert
        assertDoesNotThrow(() -> checker.validateForUpdate(newIsbn, currentIsbn, bookId));
        
        verify(bookRepository).existsByIsbnAndIdNot(newIsbn, bookId);
    }
    
    @Test
    @DisplayName("Should throw exception when ISBN changed to duplicate on update")
    void testValidateForUpdate_IsbnChangedToDuplicate() {
        // Arrange
        String newIsbn = "978-0-306-40615-7";
        String currentIsbn = "978-3-16-148410-0";
        Long bookId = 1L;
        when(bookRepository.existsByIsbnAndIdNot(newIsbn, bookId)).thenReturn(true);
        when(messageSource.getMessage(anyString(), any(), any()))
            .thenReturn("ISBN already exists");
        
        // Act & Assert
        assertThrows(DuplicateIsbnException.class, 
            () -> checker.validateForUpdate(newIsbn, currentIsbn, bookId));
        
        verify(bookRepository).existsByIsbnAndIdNot(newIsbn, bookId);
    }
    
    @Test
    @DisplayName("Should not throw exception when ISBN is null on update")
    void testValidateForUpdate_NullIsbn() {
        // Arrange
        String currentIsbn = "978-3-16-148410-0";
        Long bookId = 1L;
        
        // Act & Assert
        assertDoesNotThrow(() -> checker.validateForUpdate(null, currentIsbn, bookId));
        
        // Verify repository was never called
        verifyNoInteractions(bookRepository);
    }
}