// FUN_140015904 @ 140015904

longlong * FUN_140015904(longlong *param_1,ulonglong param_2,ulonglong param_3,byte param_4)

{
  undefined1 (*pauVar1) [32];
  ulonglong uVar2;
  longlong *plVar3;
  
  uVar2 = param_1[2];
  if (param_2 <= uVar2) {
    if (param_1[3] - uVar2 < param_3) {
      param_1 = FUN_140013404(param_1,param_3,0,param_2,param_3,param_4);
    }
    else {
      param_1[2] = uVar2 + param_3;
      plVar3 = param_1;
      if (0xf < (ulonglong)param_1[3]) {
        plVar3 = (longlong *)*param_1;
      }
      pauVar1 = (undefined1 (*) [32])((longlong)plVar3 + param_2);
      FUN_140027850((undefined8 *)(*pauVar1 + param_3),(undefined8 *)pauVar1,(uVar2 - param_2) + 1);
      FUN_140028d10(pauVar1,param_4,param_3);
    }
    return param_1;
  }
                    /* WARNING: Subroutine does not return */
  FUN_14000ea34();
}

