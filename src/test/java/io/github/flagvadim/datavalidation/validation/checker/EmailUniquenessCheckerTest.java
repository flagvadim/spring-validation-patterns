package io.github.flagvadim.datavalidation.validation.checker;

import io.github.flagvadim.datavalidation.exception.duplicate.DuplicateEmailException;
import io.github.flagvadim.datavalidation.repository.AuthorRepository;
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
@DisplayName("Email Uniqueness Checker Tests")
class EmailUniquenessCheckerTest {
    
    @Mock
    private AuthorRepository authorRepository;
    
    @Mock
    private MessageSource messageSource;
    
    @InjectMocks
    private EmailUniquenessChecker checker;
    
    @Test
    @DisplayName("Should throw exception when email exists on create")
    void testValidateForCreate_EmailExists() {
        // Arrange
        String email = "test@example.com";
        when(authorRepository.existsByEmail(email)).thenReturn(true);
        when(messageSource.getMessage(anyString(), any(), any()))
            .thenReturn("Email already exists");
        
        // Act & Assert
        assertThrows(DuplicateEmailException.class, 
            () -> checker.validateForCreate(email));
        
        verify(authorRepository).existsByEmail(email);
    }
    
    @Test
    @DisplayName("Should not throw exception when email does not exist on create")
    void testValidateForCreate_EmailNotExists() {
        // Arrange
        String email = "new@example.com";
        when(authorRepository.existsByEmail(email)).thenReturn(false);
        
        // Act & Assert
        assertDoesNotThrow(() -> checker.validateForCreate(email));
        
        verify(authorRepository).existsByEmail(email);
    }
    
    @Test
    @DisplayName("Should not check when email unchanged on update")
    void testValidateForUpdate_EmailUnchanged() {
        // Arrange
        String email = "same@example.com";
        Long authorId = 1L;
        
        // Act & Assert
        assertDoesNotThrow(() -> checker.validateForUpdate(email, email, authorId));
        
        // Verify repository was never called
        verifyNoInteractions(authorRepository);
    }
    
    @Test
    @DisplayName("Should not throw exception when email changed to new value on update")
    void testValidateForUpdate_EmailChangedToNew() {
        // Arrange
        String newEmail = "new@example.com";
        String currentEmail = "old@example.com";
        Long authorId = 1L;
        when(authorRepository.existsByEmailAndIdNot(newEmail, authorId)).thenReturn(false);
        
        // Act & Assert
        assertDoesNotThrow(() -> checker.validateForUpdate(newEmail, currentEmail, authorId));
        
        verify(authorRepository).existsByEmailAndIdNot(newEmail, authorId);
    }
    
    @Test
    @DisplayName("Should throw exception when email changed to duplicate on update")
    void testValidateForUpdate_EmailChangedToDuplicate() {
        // Arrange
        String newEmail = "duplicate@example.com";
        String currentEmail = "old@example.com";
        Long authorId = 1L;
        when(authorRepository.existsByEmailAndIdNot(newEmail, authorId)).thenReturn(true);
        when(messageSource.getMessage(anyString(), any(), any()))
            .thenReturn("Email already exists");
        
        // Act & Assert
        assertThrows(DuplicateEmailException.class, 
            () -> checker.validateForUpdate(newEmail, currentEmail, authorId));
        
        verify(authorRepository).existsByEmailAndIdNot(newEmail, authorId);
    }
    
    @Test
    @DisplayName("Should not throw exception when email is null on update")
    void testValidateForUpdate_NullEmail() {
        // Arrange
        String currentEmail = "old@example.com";
        Long authorId = 1L;
        
        // Act & Assert
        assertDoesNotThrow(() -> checker.validateForUpdate(null, currentEmail, authorId));
        
        // Verify repository was never called
        verifyNoInteractions(authorRepository);
    }
}