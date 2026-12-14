// FUN_140003980 @ 140003980

void FUN_140003980(undefined8 *param_1)

{
  longlong *plVar1;
  longlong *plVar2;
  
  plVar1 = (longlong *)param_1[1];
  for (plVar2 = (longlong *)*param_1; plVar2 != plVar1; plVar2 = plVar2 + 4) {
    FID_conflict__Tidy_deallocate(plVar2);
  }
  return;
}

