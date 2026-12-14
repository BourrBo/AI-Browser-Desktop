// FUN_1400021b4 @ 1400021b4

void FUN_1400021b4(undefined8 param_1,undefined8 param_2,longlong *param_3)

{
  char cVar1;
  longlong *plVar2;
  
  cVar1 = *(char *)((longlong)param_3 + 0x19);
  while (cVar1 == '\0') {
    FUN_1400021b4(param_1,param_2,(longlong *)param_3[2]);
    plVar2 = (longlong *)*param_3;
    FID_conflict__Tidy_deallocate(param_3 + 8);
    FID_conflict__Tidy_deallocate(param_3 + 4);
    thunk_FUN_14002d0c8(param_3);
    param_3 = plVar2;
    cVar1 = *(char *)((longlong)plVar2 + 0x19);
  }
  return;
}

