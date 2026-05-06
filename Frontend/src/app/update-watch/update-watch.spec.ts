import { ComponentFixture, TestBed } from '@angular/core/testing';

import { updateWatch } from './update-watch';

describe('updateWatch', () => {
  let component: updateWatch;
  let fixture: ComponentFixture<updateWatch>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [updateWatch]
    })
    .compileComponents();

    fixture = TestBed.createComponent(updateWatch);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
