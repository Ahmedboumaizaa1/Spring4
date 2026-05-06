import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RechercheParModel } from './recherche-par-model';

describe('RechercheParModel', () => {
  let component: RechercheParModel;
  let fixture: ComponentFixture<RechercheParModel>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RechercheParModel]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RechercheParModel);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
