import { render, screen } from '@testing-library/react';
import { MemoryRouter } from 'react-router-dom';
import Unauthorized from './Unauthorized.jsx';

describe('Unauthorized', () => {
  it('renders unauthorized message', () => {
    render(
      <MemoryRouter>
        <Unauthorized />
      </MemoryRouter>
    );
    expect(screen.getByText(/unauthorized|access denied|restricted/i)).toBeInTheDocument();
  });
});
