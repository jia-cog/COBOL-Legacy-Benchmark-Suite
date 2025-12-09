import React from 'react';
import styled from 'styled-components';

const HeaderContainer = styled.header`
  background-color: #1976d2;
  color: white;
  padding: 1rem 2rem;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
`;

const HeaderTitle = styled.h1`
  margin: 0;
  font-size: 1.25rem;
  font-weight: 500;
`;

const HeaderSubtitle = styled.p`
  margin: 0.25rem 0 0 0;
  font-size: 0.875rem;
  opacity: 0.9;
`;

interface HeaderProps {
  title?: string;
  subtitle?: string;
}

/**
 * Header component - common header for the application
 * Provides consistent branding across all pages
 */
const Header: React.FC<HeaderProps> = ({
  title = 'Portfolio Management System',
  subtitle,
}) => {
  return (
    <HeaderContainer>
      <HeaderTitle>{title}</HeaderTitle>
      {subtitle && <HeaderSubtitle>{subtitle}</HeaderSubtitle>}
    </HeaderContainer>
  );
};

export default Header;
