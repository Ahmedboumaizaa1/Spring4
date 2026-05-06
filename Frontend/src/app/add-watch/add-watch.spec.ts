import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AddWatch } from './add-watch';

describe('AddWatch', () => {
  let component: AddWatch;
  let fixture: ComponentFixture<AddWatch>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AddWatch]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AddWatch);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
