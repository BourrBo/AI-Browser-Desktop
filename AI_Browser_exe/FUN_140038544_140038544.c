// FUN_140038544 @ 140038544

ulonglong FUN_140038544(ulonglong *param_1)

{
  ushort uVar1;
  short sVar2;
  short *psVar3;
  ulonglong uVar4;
  short *psVar5;
  
  uVar1 = *(ushort *)((longlong)param_1 + 0x3a);
  psVar5 = (short *)(ulonglong)uVar1;
  if (uVar1 == 0x46) {
    if ((*param_1 & 8) == 0) {
      *(undefined1 *)((longlong)param_1 + 0x24) = 7;
      uVar4 = FUN_140038f30(param_1);
      return uVar4;
    }
  }
  else if (uVar1 == 0x4e) {
    if ((*param_1 & 8) == 0) {
      *(undefined1 *)((longlong)param_1 + 0x24) = 8;
LAB_14003857b:
      uVar4 = param_1[1];
      *(undefined1 *)(uVar4 + 0x30) = 1;
      *(undefined4 *)(uVar4 + 0x2c) = 0x16;
      uVar4 = FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,(longlong *)param_1[1])
      ;
      return uVar4 & 0xffffffffffffff00;
    }
  }
  else {
    if (*(int *)((longlong)param_1 + 0x34) != 0) goto LAB_14003857b;
    if (uVar1 == 0x49) {
      psVar3 = (short *)param_1[2];
      sVar2 = *psVar3;
      if ((sVar2 == 0x33) && (psVar3[1] == 0x32)) {
        psVar5 = psVar3 + 2;
        *(undefined4 *)((longlong)param_1 + 0x34) = 10;
        param_1[2] = (ulonglong)psVar5;
      }
      else if (sVar2 == 0x36) {
        psVar5 = (short *)0x0;
        if (psVar3[1] == 0x34) {
          psVar5 = psVar3 + 2;
          *(undefined4 *)((longlong)param_1 + 0x34) = 0xb;
          param_1[2] = (ulonglong)psVar5;
        }
      }
      else {
        psVar5 = (short *)(ulonglong)(ushort)(sVar2 - 0x58U);
        if (((ushort)(sVar2 - 0x58U) < 0x21) &&
           ((0x120821001U >> ((ulonglong)psVar5 & 0x3f) & 1) != 0)) {
          *(undefined4 *)((longlong)param_1 + 0x34) = 9;
        }
      }
    }
    else if (uVar1 == 0x4c) {
      *(undefined4 *)((longlong)param_1 + 0x34) = 8;
    }
    else if (uVar1 == 0x54) {
      *(undefined4 *)((longlong)param_1 + 0x34) = 0xd;
    }
    else {
      if (uVar1 == 0x68) {
        if (*(short *)param_1[2] == 0x68) {
          param_1[2] = (ulonglong)((short *)param_1[2] + 1);
          psVar5 = (short *)0x1;
        }
        else {
          psVar5 = (short *)0x2;
        }
      }
      else {
        if (uVar1 == 0x6a) {
          *(undefined4 *)((longlong)param_1 + 0x34) = 5;
          goto LAB_1400386ea;
        }
        if (uVar1 != 0x6c) {
          if (uVar1 == 0x74) {
            *(undefined4 *)((longlong)param_1 + 0x34) = 7;
          }
          else if (uVar1 == 0x77) {
            *(undefined4 *)((longlong)param_1 + 0x34) = 0xc;
          }
          else if (uVar1 == 0x7a) {
            *(undefined4 *)((longlong)param_1 + 0x34) = 6;
          }
          goto LAB_1400386ea;
        }
        if (*(short *)param_1[2] == 0x6c) {
          param_1[2] = (ulonglong)((short *)param_1[2] + 1);
          psVar5 = (short *)0x4;
        }
        else {
          psVar5 = (short *)0x3;
        }
      }
      *(int *)((longlong)param_1 + 0x34) = (int)psVar5;
    }
  }
LAB_1400386ea:
  return CONCAT71((int7)((ulonglong)psVar5 >> 8),1);
}

