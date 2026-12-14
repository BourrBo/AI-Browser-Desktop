// FUN_140023924 @ 140023924

longlong * FUN_140023924(longlong *param_1,char *param_2)

{
  size_t sVar1;
  longlong *plVar2;
  
  sVar1 = strlen(param_2);
  if ((ulonglong)param_1[3] < sVar1) {
    param_1 = FUN_1400132f8(param_1,sVar1,0,(undefined8 *)param_2);
  }
  else {
    plVar2 = param_1;
    if (0xf < (ulonglong)param_1[3]) {
      plVar2 = (longlong *)*param_1;
    }
    param_1[2] = sVar1;
    FUN_140027850(plVar2,(undefined8 *)param_2,sVar1);
    *(undefined1 *)((longlong)plVar2 + sVar1) = 0;
  }
  return param_1;
}

