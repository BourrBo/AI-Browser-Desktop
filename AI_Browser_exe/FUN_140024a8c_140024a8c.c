// FUN_140024a8c @ 140024a8c

longlong * FUN_140024a8c(longlong *param_1,longlong param_2,undefined8 param_3,undefined8 param_4)

{
  int iVar1;
  ulonglong *puVar2;
  ulonglong uVar3;
  longlong *plVar4;
  undefined8 local_res18;
  undefined8 local_res20;
  undefined8 local_40 [3];
  
  local_res18 = param_3;
  local_res20 = param_4;
  if (param_2 != 0) {
    *param_1 = 0;
    param_1[1] = 0;
    param_1[2] = 0;
    param_1[3] = 7;
    *(undefined2 *)param_1 = 0;
    puVar2 = (ulonglong *)FUN_140012ba8();
    do {
      uVar3 = param_1[2] + 0x100;
      if ((ulonglong)param_1[2] < uVar3) {
        FUN_140018a4c(param_1,0x100,0);
      }
      else {
        param_1[2] = uVar3;
        plVar4 = param_1;
        if (7 < (ulonglong)param_1[3]) {
          plVar4 = (longlong *)*param_1;
        }
        *(undefined2 *)((longlong)plVar4 + uVar3 * 2) = 0;
      }
      plVar4 = param_1;
      if (7 < (ulonglong)param_1[3]) {
        plVar4 = (longlong *)*param_1;
      }
      uVar3 = FUN_14003a1a0(*puVar2,(undefined2 *)plVar4,param_1[2],0xffffffffffffffff,param_2,
                            (undefined4 *)0x0,&local_res18);
      iVar1 = (int)uVar3;
      if (iVar1 < 0) {
        iVar1 = -1;
      }
    } while (iVar1 == -1);
    uVar3 = (ulonglong)iVar1;
    if ((ulonglong)param_1[2] < uVar3) {
      FUN_140018a4c(param_1,uVar3 - param_1[2],0);
    }
    else {
      param_1[2] = uVar3;
      plVar4 = param_1;
      if (7 < (ulonglong)param_1[3]) {
        plVar4 = (longlong *)*param_1;
      }
      *(undefined2 *)((longlong)plVar4 + uVar3 * 2) = 0;
    }
    return param_1;
  }
  FUN_140023ec0(local_40,0x140058258);
                    /* WARNING: Subroutine does not return */
  _CxxThrowException(local_40,(ThrowInfo *)&DAT_14006f648);
}

