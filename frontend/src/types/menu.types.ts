/**
 * Menu type definitions for the Portfolio Management System
 * These types align with the COBOL system's menu structure from INQONLN.cbl and INQSET.bms
 */

/**
 * MenuOption type matching the COBOL system's three menu options
 * - PORTFOLIO: Portfolio Position Inquiry (maps to INQP/INQPORT.cbl)
 * - HISTORY: Transaction History (maps to INQH/INQHIST.cbl)
 * - EXIT: Session termination
 */
export type MenuOption = 'PORTFOLIO' | 'HISTORY' | 'EXIT';

/**
 * MenuState interface - defines the state structure for menu management
 */
export interface MenuState {
  currentOption: MenuOption | null;
  isLoading: boolean;
  errorMessage: string | null;
  previousOption: MenuOption | null;
}

/**
 * NavigationProps interface - defines props for navigation components
 */
export interface NavigationProps {
  onNavigate: (option: MenuOption) => void;
  currentOption: MenuOption | null;
  isDisabled?: boolean;
}

/**
 * MenuItem interface - represents a single menu item configuration
 */
export interface MenuItem {
  id: MenuOption;
  label: string;
  description: string;
  path: string;
}

/**
 * Menu configuration matching the COBOL MENMAP screen layout
 */
export const MENU_ITEMS: MenuItem[] = [
  {
    id: 'PORTFOLIO',
    label: '1. Portfolio Position Inquiry',
    description: 'View current portfolio positions',
    path: '/portfolio',
  },
  {
    id: 'HISTORY',
    label: '2. Transaction History',
    description: 'View transaction history',
    path: '/history',
  },
  {
    id: 'EXIT',
    label: '3. Exit',
    description: 'Exit the application',
    path: '/',
  },
];
