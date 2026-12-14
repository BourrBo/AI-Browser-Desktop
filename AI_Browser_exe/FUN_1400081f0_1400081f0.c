// FUN_1400081f0 @ 1400081f0

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

ulonglong FUN_1400081f0(longlong *param_1,longlong *param_2,ulonglong param_3,short *param_4,
                       char param_5)

{
  longlong *plVar1;
  char cVar2;
  short sVar3;
  short sVar4;
  _Locimp *p_Var5;
  undefined8 *puVar6;
  undefined8 ****ppppuVar7;
  undefined1 uVar8;
  ulonglong uVar9;
  longlong lVar10;
  ulonglong uVar11;
  ulonglong uVar12;
  ulonglong uVar13;
  bool bVar14;
  undefined1 auStack_b8 [32];
  char local_98;
  uint local_94;
  longlong *local_90;
  _Facet_base *local_88;
  _Locimp *local_80;
  undefined8 ***local_78;
  undefined8 uStack_70;
  undefined8 local_68;
  ulonglong local_60;
  ulonglong local_58;
  
  local_58 = DAT_140071348 ^ (ulonglong)auStack_b8;
  lVar10 = 0;
  uVar12 = 1;
  if (*param_4 != 0) {
    sVar3 = *param_4;
    uVar13 = param_3;
    do {
      param_3 = uVar13 + 1;
      if (sVar3 != *param_4) {
        param_3 = uVar13;
      }
      lVar10 = lVar10 + 1;
      sVar3 = param_4[lVar10];
      uVar13 = param_3;
    } while (sVar3 != 0);
  }
  local_78 = (undefined8 ****)0x0;
  uStack_70 = 0;
  local_68 = 0;
  local_60 = 0;
  local_90 = param_2;
  FUN_140008008((undefined1 (*) [32])&local_78,0,param_3);
  p_Var5 = FUN_140025070('\x01');
  local_80 = p_Var5;
  local_88 = FUN_140002bf4((longlong)&local_88);
  if ((p_Var5 != (_Locimp *)0x0) &&
     (puVar6 = (undefined8 *)(**(code **)(*(longlong *)p_Var5 + 0x10))(p_Var5),
     puVar6 != (undefined8 *)0x0)) {
    (**(code **)*puVar6)(puVar6,1);
  }
  uVar9 = 0;
  local_98 = '\0';
  uVar11 = 0xfffffffe;
  local_94 = 0xfffffffe;
  uVar13 = uVar9;
  if (param_3 == 0) {
LAB_1400082c7:
    if (0xf < local_60) {
      ppppuVar7 = (undefined8 ****)local_78;
      if ((0xfff < local_60 + 1) &&
         (ppppuVar7 = (undefined8 ****)local_78[-1],
         0x1f < (ulonglong)((longlong)local_78 + (-8 - (longlong)ppppuVar7)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(ppppuVar7);
    }
    return uVar11;
  }
  do {
    do {
      for (; (param_4[uVar9] != 0 && (param_4[uVar9] != *param_4)); uVar9 = uVar9 + 1) {
      }
      bVar14 = 0xf < local_60;
      ppppuVar7 = &local_78;
      if (bVar14) {
        ppppuVar7 = (undefined8 ****)local_78;
      }
      if (*(char *)((longlong)ppppuVar7 + uVar13) == '\0') {
        uVar9 = uVar9 + uVar12;
        if ((param_4[uVar9] == *param_4) || (param_4[uVar9] == 0)) {
          ppppuVar7 = &local_78;
          if (bVar14) {
            ppppuVar7 = (undefined8 ****)local_78;
          }
          local_94 = (uint)uVar13;
          uVar11 = uVar13 & 0xffffffff;
        }
        else {
          cVar2 = FUN_1400106e0(param_1,local_90);
          if (cVar2 == '\0') {
            if (param_5 == '\x01') {
              if ((char)param_1[1] == '\0') {
                plVar1 = (longlong *)*param_1;
                if (plVar1 == (longlong *)0x0) {
LAB_1400083dd:
                  *param_1 = 0;
                }
                else {
                  if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
                    sVar3 = (**(code **)(*plVar1 + 0x30))();
                  }
                  else {
                    sVar3 = **(short **)plVar1[7];
                  }
                  if (sVar3 == -1) goto LAB_1400083dd;
                  *(short *)((longlong)param_1 + 10) = sVar3;
                }
                *(undefined1 *)(param_1 + 1) = 1;
              }
              bVar14 = param_4[uVar9] == *(short *)((longlong)param_1 + 10);
            }
            else {
              sVar3 = (**(code **)(*(longlong *)local_88 + 0x40))(local_88,param_4[uVar9]);
              if ((char)param_1[1] == '\0') {
                plVar1 = (longlong *)*param_1;
                if (plVar1 == (longlong *)0x0) {
LAB_140008444:
                  *param_1 = 0;
                }
                else {
                  if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
                    sVar4 = (**(code **)(*plVar1 + 0x30))(plVar1);
                  }
                  else {
                    sVar4 = **(short **)plVar1[7];
                  }
                  if (sVar4 == -1) goto LAB_140008444;
                  *(short *)((longlong)param_1 + 10) = sVar4;
                }
                *(undefined1 *)(param_1 + 1) = 1;
              }
              sVar4 = (**(code **)(*(longlong *)local_88 + 0x40))
                                (local_88,*(undefined2 *)((longlong)param_1 + 10));
              bVar14 = sVar3 == sVar4;
              uVar11 = (ulonglong)local_94;
            }
            if (bVar14) {
              local_98 = '\x01';
              goto LAB_1400084ae;
            }
          }
          ppppuVar7 = &local_78;
          if (0xf < local_60) {
            ppppuVar7 = (undefined8 ****)local_78;
          }
        }
        uVar8 = 0x7f;
        if (uVar12 < 0x7f) {
          uVar8 = (undefined1)uVar12;
        }
        *(undefined1 *)((longlong)ppppuVar7 + uVar13) = uVar8;
      }
      else {
        ppppuVar7 = &local_78;
        if (bVar14) {
          ppppuVar7 = (undefined8 ****)local_78;
        }
        uVar9 = uVar9 + (longlong)*(char *)((longlong)ppppuVar7 + uVar13);
      }
LAB_1400084ae:
      uVar13 = uVar13 + 1;
    } while (uVar13 < param_3);
    if ((local_98 == '\0') || (cVar2 = FUN_1400106e0(param_1,local_90), cVar2 != '\0'))
    goto LAB_1400082c7;
    uVar12 = uVar12 + 1;
    FUN_14000a138(param_1);
    uVar11 = 0xffffffff;
    local_94 = 0xffffffff;
    uVar9 = 0;
    local_98 = '\0';
    uVar13 = uVar9;
  } while( true );
}

