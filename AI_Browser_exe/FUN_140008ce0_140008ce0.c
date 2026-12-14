// FUN_140008ce0 @ 140008ce0

longlong * FUN_140008ce0(longlong *param_1,longlong *param_2,ulonglong param_3)

{
  int iVar1;
  int *piVar2;
  bool bVar3;
  ulonglong uVar4;
  longlong *plVar5;
  error_code *peVar6;
  uint uVar7;
  char *pcVar8;
  uint uVar9;
  undefined4 local_60 [4];
  failure local_50 [40];
  
  uVar7 = (uint)param_3;
  uVar9 = 0;
  bVar3 = false;
  plVar5 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
  if (plVar5 != (longlong *)0x0) {
    (**(code **)(*plVar5 + 8))();
  }
  uVar4 = FUN_14000debc(param_1,'\x01');
  if ((char)uVar4 != '\0') {
    param_2[2] = 0;
    plVar5 = param_2;
    if (0xf < (ulonglong)param_2[3]) {
      plVar5 = (longlong *)*param_2;
    }
    *(undefined1 *)plVar5 = 0;
    plVar5 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
    if ((*(byte **)plVar5[7] == (byte *)0x0) || (*(int *)plVar5[10] < 1)) {
      uVar9 = (**(code **)(*plVar5 + 0x30))();
    }
    else {
      uVar9 = (uint)**(byte **)plVar5[7];
    }
    while (uVar9 != 0xffffffff) {
      if (uVar9 == (uVar7 & 0xff)) {
        bVar3 = true;
        plVar5 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
        if ((*(longlong *)plVar5[7] == 0) || (piVar2 = (int *)plVar5[10], *piVar2 < 1)) {
          (**(code **)(*plVar5 + 0x38))();
          uVar9 = 0;
        }
        else {
          *piVar2 = *piVar2 + -1;
          *(longlong *)plVar5[7] = *(longlong *)plVar5[7] + 1;
          uVar9 = 0;
        }
        goto LAB_140008df3;
      }
      uVar4 = param_2[2];
      if (0x7ffffffffffffffe < uVar4) {
        uVar9 = 2;
        goto LAB_140008df3;
      }
      if (uVar4 < (ulonglong)param_2[3]) {
        param_2[2] = uVar4 + 1;
        plVar5 = param_2;
        if (0xf < (ulonglong)param_2[3]) {
          plVar5 = (longlong *)*param_2;
        }
        *(char *)((longlong)plVar5 + uVar4) = (char)uVar9;
        *(undefined1 *)((longlong)plVar5 + uVar4 + 1) = 0;
      }
      else {
        param_3 = param_3 & 0xffffffffffffff00;
        FUN_140008900(param_2,1,param_3,(char)uVar9);
      }
      bVar3 = true;
      uVar9 = FUN_140012324(*(longlong **)
                             ((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1));
    }
    uVar9 = 1;
LAB_140008df3:
    if (bVar3) goto LAB_140008e70;
  }
  uVar9 = uVar9 | 2;
LAB_140008e70:
  iVar1 = *(int *)(*param_1 + 4);
  uVar7 = ~-(uint)(*(longlong *)((longlong)param_1 + (longlong)iVar1 + 0x48) != 0) & 4 |
          uVar9 | *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) & 0x17;
  *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) = uVar7;
  uVar7 = uVar7 & *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x14);
  if (uVar7 != 0) {
    if ((uVar7 & 4) == 0) {
      pcVar8 = "ios_base::failbit set";
      if ((uVar7 & 2) == 0) {
        pcVar8 = "ios_base::eofbit set";
      }
    }
    else {
      pcVar8 = "ios_base::badbit set";
    }
    peVar6 = (error_code *)FUN_1400071e4(local_60,1);
    std::ios_base::failure::failure(local_50,pcVar8,peVar6);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_50,(ThrowInfo *)&DAT_14006f448);
  }
  plVar5 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
  if (plVar5 != (longlong *)0x0) {
    (**(code **)(*plVar5 + 0x10))();
  }
  return param_1;
}

