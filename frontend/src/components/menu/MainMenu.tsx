import React from 'react';
import styled from 'styled-components';
import { MenuOption, NavigationProps, MENU_ITEMS } from '../../types/menu.types';

const MenuContainer = styled.div`
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 2rem;
  max-width: 600px;
  margin: 0 auto;
`;

const MenuTitle = styled.h1`
  font-size: 1.5rem;
  margin-bottom: 2rem;
  color: #333;
`;

const MenuList = styled.ul`
  list-style: none;
  padding: 0;
  width: 100%;
`;

const MenuItemButton = styled.button<{ $isSelected: boolean }>`
  width: 100%;
  padding: 1rem 1.5rem;
  margin-bottom: 0.5rem;
  border: 1px solid #ccc;
  border-radius: 4px;
  background-color: ${(props) => (props.$isSelected ? '#e3f2fd' : '#fff')};
  cursor: pointer;
  text-align: left;
  font-size: 1rem;
  transition: background-color 0.2s ease;

  &:hover:not(:disabled) {
    background-color: #f5f5f5;
  }

  &:disabled {
    cursor: not-allowed;
    opacity: 0.6;
  }
`;

const MenuItemLabel = styled.span`
  font-weight: 500;
`;

const MenuItemDescription = styled.p`
  margin: 0.25rem 0 0 0;
  font-size: 0.875rem;
  color: #666;
`;

/**
 * MainMenu component - displays the three menu options matching the COBOL MENMAP screen
 * Options: Portfolio Position Inquiry, Transaction History, Exit
 */
const MainMenu: React.FC<NavigationProps> = ({
  onNavigate,
  currentOption,
  isDisabled = false,
}) => {
  const handleMenuClick = (option: MenuOption): void => {
    if (!isDisabled) {
      onNavigate(option);
    }
  };

  return (
    <MenuContainer>
      <MenuTitle>Portfolio Management System</MenuTitle>
      <MenuList>
        {MENU_ITEMS.map((item) => (
          <li key={item.id}>
            <MenuItemButton
              $isSelected={currentOption === item.id}
              onClick={() => handleMenuClick(item.id)}
              disabled={isDisabled}
              aria-label={item.description}
            >
              <MenuItemLabel>{item.label}</MenuItemLabel>
              <MenuItemDescription>{item.description}</MenuItemDescription>
            </MenuItemButton>
          </li>
        ))}
      </MenuList>
    </MenuContainer>
  );
};

export default MainMenu;
