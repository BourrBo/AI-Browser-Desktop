// FUN_14000dba0 @ 14000dba0

void FUN_14000dba0(longlong param_1,undefined8 *param_2,ulonglong param_3,uint param_4)

{
  longlong lVar1;
  ulonglong uVar2;
  undefined8 *puVar3;
  undefined8 *puVar4;
  uint uVar5;
  
  uVar5 = param_4 & 0xffffffdf;
  if (param_3 < 0x80000000) {
    if ((param_3 == 0) || (((byte)uVar5 & 6) == 6)) {
      *(undefined8 *)(param_1 + 0x68) = 0;
    }
    else {
      uVar2 = param_3 * 2;
      if (uVar2 < 0x1000) {
        if (uVar2 == 0) {
          puVar3 = (undefined8 *)0x0;
        }
        else {
          puVar3 = (undefined8 *)FUN_140026798(uVar2);
        }
      }
      else {
        puVar3 = (undefined8 *)FUN_140001794(uVar2);
      }
      FUN_140027850(puVar3,param_2,uVar2);
      *(ulonglong *)(param_1 + 0x68) = uVar2 + (longlong)puVar3;
      if ((param_4 & 4) == 0) {
        **(undefined8 **)(param_1 + 0x18) = puVar3;
        **(undefined8 **)(param_1 + 0x38) = puVar3;
        **(undefined4 **)(param_1 + 0x50) = (int)((longlong)uVar2 >> 1);
      }
      if ((param_4 & 2) == 0) {
        puVar4 = puVar3;
        if ((param_4 & 0x18) != 0) {
          puVar4 = *(undefined8 **)(param_1 + 0x68);
        }
        lVar1 = *(longlong *)(param_1 + 0x68);
        **(undefined8 **)(param_1 + 0x20) = puVar3;
        **(longlong **)(param_1 + 0x40) = (longlong)puVar4;
        **(undefined4 **)(param_1 + 0x58) = (int)(lVar1 - (longlong)puVar4 >> 1);
        if ((param_4 & 4) != 0) {
          **(undefined8 **)(param_1 + 0x18) = puVar3;
          **(undefined8 **)(param_1 + 0x38) = 0;
          **(undefined4 **)(param_1 + 0x50) = (int)((longlong)puVar3 >> 1);
        }
      }
      uVar5 = uVar5 | 1;
    }
    *(uint *)(param_1 + 0x70) = uVar5;
    return;
  }
                    /* WARNING: Subroutine does not return */
  FUN_140024e20();
}

