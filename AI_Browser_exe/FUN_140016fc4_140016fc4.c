// FUN_140016fc4 @ 140016fc4

longlong * FUN_140016fc4(longlong *param_1,longlong *param_2,longlong *param_3)

{
  longlong *plVar1;
  
  while (plVar1 = param_2, plVar1 != param_1) {
    param_2 = plVar1 + -4;
    param_3 = param_3 + -4;
    if (param_3 != param_2) {
      FID_conflict__Tidy_deallocate(param_3);
      FUN_140027850(param_3,param_2,0x20);
      plVar1[-2] = 0;
      plVar1[-1] = 7;
      *(undefined2 *)param_2 = 0;
    }
  }
  return param_3;
}

