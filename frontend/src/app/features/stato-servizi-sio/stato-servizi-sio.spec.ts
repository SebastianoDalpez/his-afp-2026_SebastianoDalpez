import { ComponentFixture, TestBed } from '@angular/core/testing';
import { StatoServiziSio } from './stato-servizi-sio';

describe('StatoServiziSio', () => {
  let component: StatoServiziSio;
  let fixture: ComponentFixture<StatoServiziSio>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [StatoServiziSio],
    }).compileComponents();

    fixture = TestBed.createComponent(StatoServiziSio);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
