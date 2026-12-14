// FUN_14004f66c @ 14004f66c

byte * FUN_14004f66c(byte *param_1,uint param_2,int param_3,byte param_4)

{
  int iVar1;
  undefined4 uVar2;
  ulong *puVar3;
  undefined8 uVar4;
  uint uVar5;
  uint uVar6;
  int local_res10 [2];
  
  *param_1 = 0;
  uVar5 = param_2 & 3;
  uVar6 = 0xffffffff;
  if (uVar5 == 0) {
    iVar1 = -0x80000000;
  }
  else if (uVar5 == 1) {
    iVar1 = (-(uint)((param_2 & 0x70000) != 0 && (param_2 & 8) != 0) & 0x80000000) + 0x40000000;
  }
  else if (uVar5 == 2) {
    iVar1 = -0x40000000;
  }
  else {
    puVar3 = __doserrno();
    *puVar3 = 0x16;
    FUN_14002d030();
    iVar1 = -1;
  }
  *(int *)(param_1 + 4) = iVar1;
  uVar5 = param_2 & 0x700;
  if (uVar5 == 0) {
LAB_14004f750:
    uVar2 = 3;
  }
  else if (uVar5 == 0x100) {
    uVar2 = 4;
  }
  else if (uVar5 == 0x200) {
LAB_14004f742:
    uVar2 = 5;
  }
  else if (uVar5 == 0x300) {
    uVar2 = 2;
  }
  else {
    if (uVar5 == 0x400) goto LAB_14004f750;
    if (uVar5 != 0x500) {
      if (uVar5 == 0x600) goto LAB_14004f742;
      if (uVar5 != 0x700) {
        puVar3 = __doserrno();
        *puVar3 = 0x16;
        FUN_14002d030();
        uVar2 = 0xffffffff;
        goto LAB_14004f755;
      }
    }
    uVar2 = 1;
  }
LAB_14004f755:
  *(undefined4 *)(param_1 + 8) = uVar2;
  if (param_3 == 0x10) {
    uVar6 = 0;
  }
  else if (param_3 == 0x20) {
    uVar6 = 1;
  }
  else if (param_3 == 0x30) {
    uVar6 = 2;
  }
  else if (param_3 == 0x40) {
    uVar6 = 3;
  }
  else if (param_3 == 0x80) {
    uVar6 = (uint)(*(int *)(param_1 + 4) == -0x80000000);
  }
  else {
    puVar3 = __doserrno();
    *puVar3 = 0x16;
    FUN_14002d030();
  }
  param_1[0x14] = 0;
  param_1[0x15] = 0;
  param_1[0x16] = 0;
  param_1[0x17] = 0;
  *(uint *)(param_1 + 0xc) = uVar6;
  param_1[0x10] = 0x80;
  param_1[0x11] = 0;
  param_1[0x12] = 0;
  param_1[0x13] = 0;
  if ((char)param_2 < '\0') {
    *param_1 = *param_1 | 0x10;
  }
  if ((param_2 & 0x8000) == 0) {
    if ((param_2 & 0x74000) == 0) {
      uVar4 = FUN_14003d8cc(local_res10);
      if ((int)uVar4 != 0) {
                    /* WARNING: Subroutine does not return */
        _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
      }
      if (local_res10[0] == 0x8000) goto LAB_14004f7e7;
    }
    *param_1 = *param_1 | 0x80;
  }
LAB_14004f7e7:
  if (((param_2 & 0x100) != 0) && (-1 < (char)(~(byte)DAT_140074708 & param_4))) {
    param_1[0x10] = 1;
    param_1[0x11] = 0;
    param_1[0x12] = 0;
    param_1[0x13] = 0;
  }
  if ((param_2 & 0x40) != 0) {
    *(uint *)(param_1 + 0x14) = *(uint *)(param_1 + 0x14) | 0x4000000;
    *(uint *)(param_1 + 4) = *(uint *)(param_1 + 4) | 0x10000;
    *(uint *)(param_1 + 0xc) = *(uint *)(param_1 + 0xc) | 4;
  }
  if ((param_2 >> 0xc & 1) != 0) {
    *(uint *)(param_1 + 0x10) = *(uint *)(param_1 + 0x10) | 0x100;
  }
  if ((param_2 >> 0xd & 1) != 0) {
    *(uint *)(param_1 + 0x14) = *(uint *)(param_1 + 0x14) | 0x2000000;
  }
  if ((param_2 & 0x20) == 0) {
    if ((param_2 & 0x10) != 0) {
      *(uint *)(param_1 + 0x14) = *(uint *)(param_1 + 0x14) | 0x10000000;
    }
  }
  else {
    *(uint *)(param_1 + 0x14) = *(uint *)(param_1 + 0x14) | 0x8000000;
  }
  return param_1;
}

