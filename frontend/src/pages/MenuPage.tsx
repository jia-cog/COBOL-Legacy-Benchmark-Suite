import React from 'react';
import styled from 'styled-components';
import { Header } from '../components/common';
import { MainMenu } from '../components/menu';
import { useMenuNavigation } from '../hooks';

const PageContainer = styled.div`
  min-height: 100vh;
  background-color: #f5f5f5;
`;

const ContentContainer = styled.main`
  padding: 2rem;
`;

const ErrorMessage = styled.div`
  background-color: #ffebee;
  color: #c62828;
  padding: 1rem;
  margin: 1rem 2rem;
  border-radius: 4px;
  border: 1px solid #ef9a9a;
`;

/**
 * MenuPage component - main menu page that serves as the landing page
 * Displays the main menu with three options matching the COBOL MENMAP screen:
 * - Portfolio Position Inquiry
 * - Transaction History
 * - Exit
 */
const MenuPage: React.FC = () => {
  const { menuState, handleNavigate, clearError } = useMenuNavigation();

  return (
    <PageContainer>
      <Header subtitle="Select an option from the menu below" />
      {menuState.errorMessage && (
        <ErrorMessage onClick={clearError}>
          {menuState.errorMessage}
        </ErrorMessage>
      )}
      <ContentContainer>
        <MainMenu
          onNavigate={handleNavigate}
          currentOption={menuState.currentOption}
          isDisabled={menuState.isLoading}
        />
      </ContentContainer>
    </PageContainer>
  );
};

export default MenuPage;
