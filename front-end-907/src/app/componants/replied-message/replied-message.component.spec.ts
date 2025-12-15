import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RepliedMessageComponent } from './replied-message.component';

describe('RepliedMessageComponent', () => {
  let component: RepliedMessageComponent;
  let fixture: ComponentFixture<RepliedMessageComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ RepliedMessageComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(RepliedMessageComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
