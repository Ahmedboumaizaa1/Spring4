import { ComponentFixture, TestBed } from '@angular/core/testing';

import { UpdateModel } from './update-model';

describe('UpdateModel', () => {
  let component: UpdateModel;
  let fixture: ComponentFixture<UpdateModel>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [UpdateModel]
    })
    .compileComponents();

    fixture = TestBed.createComponent(UpdateModel);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
