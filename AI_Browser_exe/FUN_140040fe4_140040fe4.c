// FUN_140040fe4 @ 140040fe4

undefined8
FUN_140040fe4(int param_1,int param_2,undefined8 param_3,undefined8 param_4,undefined8 param_5,
             uint param_6)

{
  int *piVar1;
  undefined8 uVar2;
  int iVar3;
  int local_38 [2];
  undefined *local_30;
  undefined8 local_28;
  undefined8 local_20;
  undefined8 local_18;
  
  iVar3 = 0;
  piVar1 = &DAT_14005f960;
  do {
    if (*piVar1 == param_2) {
      local_30 = (&PTR_DAT_14005f968)[(longlong)iVar3 * 2];
      if (local_30 != (undefined *)0x0) {
        local_38[0] = param_1;
        local_18 = param_5;
        local_28 = param_3;
        local_20 = param_4;
        _ctrlfp(param_6,0xffc0);
        uVar2 = FUN_14003d788(local_38);
        if ((int)uVar2 != 0) {
          return local_18;
        }
        FUN_140040fb4(param_1);
        return local_18;
      }
      goto LAB_140041028;
    }
    iVar3 = iVar3 + 1;
    piVar1 = piVar1 + 4;
  } while ((longlong)piVar1 < 0x14005fb30);
  local_30 = (undefined *)0x0;
LAB_140041028:
  _ctrlfp(param_6,0xffc0);
  FUN_140040fb4(param_1);
  return param_5;
}

