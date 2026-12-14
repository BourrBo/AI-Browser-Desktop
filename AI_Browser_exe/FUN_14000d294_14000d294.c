// FUN_14000d294 @ 14000d294

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

byte FUN_14000d294(undefined8 param_1,char *param_2,longlong *param_3,longlong *param_4,uint param_5
                  ,longlong param_6)

{
  longlong *plVar1;
  int *piVar2;
  short *psVar3;
  short *psVar4;
  char cVar5;
  undefined1 uVar6;
  byte bVar7;
  char cVar8;
  short sVar9;
  uint uVar10;
  _Facet_base *p_Var11;
  undefined1 (*pauVar12) [32];
  ulonglong uVar13;
  char ****ppppcVar14;
  byte bVar15;
  longlong lVar16;
  char ****ppppcVar17;
  ulonglong uVar18;
  char *pcVar19;
  undefined1 auStack_f8 [32];
  char local_d8;
  char local_d7;
  short local_d4;
  char *local_d0;
  char *local_c8;
  longlong *local_c0;
  char ***local_b8;
  undefined8 uStack_b0;
  ulonglong local_a8;
  ulonglong local_a0;
  char ***local_98 [2];
  longlong local_88;
  ulonglong local_80;
  short local_78 [22];
  short local_4c;
  short local_4a;
  short local_48;
  short local_46;
  undefined1 local_44 [4];
  ulonglong local_40;
  
  local_40 = DAT_140071348 ^ (ulonglong)auStack_f8;
  local_c8 = param_2;
  local_c0 = param_4;
  p_Var11 = FUN_1400094a4(param_6);
  (**(code **)(*(longlong *)p_Var11 + 0x28))(p_Var11,local_98);
  if (local_88 == 0) {
    local_d4 = 0;
  }
  else {
    local_d4 = (**(code **)(*(longlong *)p_Var11 + 0x20))(p_Var11);
  }
  p_Var11 = FUN_140002bf4(param_6);
  (**(code **)(*(longlong *)p_Var11 + 0x58))(p_Var11,"0123456789ABCDEFabcdef-+Xx");
  local_d0 = param_2;
  cVar5 = FUN_1400106e0(param_3,param_4);
  pcVar19 = param_2;
  if (cVar5 == '\0') {
    cVar5 = (char)param_3[1];
    if (cVar5 == '\0') {
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000d38a:
        *param_3 = 0;
      }
      else {
        if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
          sVar9 = (**(code **)(*plVar1 + 0x30))();
        }
        else {
          sVar9 = **(short **)plVar1[7];
        }
        if (sVar9 == -1) goto LAB_14000d38a;
        *(short *)((longlong)param_3 + 10) = sVar9;
      }
      *(undefined1 *)(param_3 + 1) = 1;
      cVar5 = '\x01';
    }
    sVar9 = *(short *)((longlong)param_3 + 10);
    if (sVar9 == local_4a) {
      *param_2 = '+';
      pcVar19 = param_2 + 1;
      plVar1 = (longlong *)*param_3;
      local_d0 = pcVar19;
      if (plVar1 == (longlong *)0x0) {
LAB_14000d3e9:
        *param_3 = 0;
        uVar6 = 1;
      }
      else {
        if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
          sVar9 = (**(code **)(*plVar1 + 0x38))();
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar3 = *(short **)plVar1[7];
          *(short **)plVar1[7] = psVar3 + 1;
          sVar9 = *psVar3;
        }
        if (sVar9 == -1) goto LAB_14000d3e9;
        uVar6 = 0;
      }
      *(undefined1 *)(param_3 + 1) = uVar6;
    }
    else {
      if (cVar5 == '\0') {
        plVar1 = (longlong *)*param_3;
        if (plVar1 == (longlong *)0x0) {
LAB_14000d42d:
          *param_3 = 0;
          sVar9 = *(short *)((longlong)param_3 + 10);
        }
        else {
          if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
            sVar9 = (**(code **)(*plVar1 + 0x30))();
          }
          else {
            sVar9 = **(short **)plVar1[7];
          }
          if (sVar9 == -1) goto LAB_14000d42d;
          *(short *)((longlong)param_3 + 10) = sVar9;
        }
        *(undefined1 *)(param_3 + 1) = 1;
      }
      if (sVar9 == local_4c) {
        *param_2 = '-';
        pcVar19 = param_2 + 1;
        plVar1 = (longlong *)*param_3;
        local_d0 = pcVar19;
        if (plVar1 != (longlong *)0x0) {
          if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
            sVar9 = (**(code **)(*plVar1 + 0x38))();
          }
          else {
            *piVar2 = *piVar2 + -1;
            psVar3 = *(short **)plVar1[7];
            *(short **)plVar1[7] = psVar3 + 1;
            sVar9 = *psVar3;
          }
          if (sVar9 != -1) {
            *(undefined1 *)(param_3 + 1) = 0;
            goto LAB_14000d492;
          }
        }
        *param_3 = 0;
        *(undefined1 *)(param_3 + 1) = 1;
      }
    }
  }
LAB_14000d492:
  uVar10 = param_5 & 0xe00;
  uVar18 = 10;
  if (uVar10 == 0x400) {
    bVar15 = 8;
  }
  else if (uVar10 == 0x800) {
    bVar15 = 0x10;
  }
  else {
    bVar15 = -(uVar10 != 0) & 10;
  }
  bVar7 = 0;
  local_d8 = '\0';
  local_d7 = '\0';
  cVar5 = FUN_1400106e0(param_3,param_4);
  if (cVar5 == '\0') {
    if ((char)param_3[1] == '\0') {
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000d527:
        *param_3 = 0;
      }
      else {
        if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
          sVar9 = (**(code **)(*plVar1 + 0x30))();
        }
        else {
          sVar9 = **(short **)plVar1[7];
        }
        if (sVar9 == -1) goto LAB_14000d527;
        *(short *)((longlong)param_3 + 10) = sVar9;
      }
      *(undefined1 *)(param_3 + 1) = 1;
    }
    if (*(short *)((longlong)param_3 + 10) != local_78[0]) goto LAB_14000d6c1;
    bVar7 = 1;
    local_d8 = '\x01';
    plVar1 = (longlong *)*param_3;
    if (plVar1 == (longlong *)0x0) {
LAB_14000d58b:
      *param_3 = 0;
      uVar6 = 1;
    }
    else {
      if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
        sVar9 = (**(code **)(*plVar1 + 0x38))();
      }
      else {
        *piVar2 = *piVar2 + -1;
        psVar3 = *(short **)plVar1[7];
        *(short **)plVar1[7] = psVar3 + 1;
        sVar9 = *psVar3;
      }
      if (sVar9 == -1) goto LAB_14000d58b;
      uVar6 = 0;
    }
    *(undefined1 *)(param_3 + 1) = uVar6;
    cVar5 = FUN_1400106e0(param_3,param_4);
    if (cVar5 != '\0') {
LAB_14000d6b6:
      if (bVar15 == 0) {
        bVar15 = 8;
        goto LAB_14000d6cf;
      }
      goto LAB_14000d6c5;
    }
    cVar5 = (char)param_3[1];
    if (cVar5 == '\0') {
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000d5ec:
        *param_3 = 0;
      }
      else {
        if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
          sVar9 = (**(code **)(*plVar1 + 0x30))();
        }
        else {
          sVar9 = **(short **)plVar1[7];
        }
        if (sVar9 == -1) goto LAB_14000d5ec;
        *(short *)((longlong)param_3 + 10) = sVar9;
      }
      *(undefined1 *)(param_3 + 1) = 1;
      cVar5 = '\x01';
    }
    sVar9 = *(short *)((longlong)param_3 + 10);
    if (sVar9 != local_46) {
      if (cVar5 == '\0') {
        plVar1 = (longlong *)*param_3;
        if (plVar1 == (longlong *)0x0) {
LAB_14000d63f:
          *param_3 = 0;
          sVar9 = *(short *)((longlong)param_3 + 10);
        }
        else {
          if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
            sVar9 = (**(code **)(*plVar1 + 0x30))();
          }
          else {
            sVar9 = **(short **)plVar1[7];
          }
          if (sVar9 == -1) goto LAB_14000d63f;
          *(short *)((longlong)param_3 + 10) = sVar9;
        }
        *(undefined1 *)(param_3 + 1) = 1;
      }
      if (sVar9 != local_48) goto LAB_14000d6b6;
    }
    if ((bVar15 & 0xef) != 0) goto LAB_14000d6c5;
    bVar15 = 0x10;
    bVar7 = 0;
    local_d8 = '\0';
    plVar1 = (longlong *)*param_3;
    if (plVar1 == (longlong *)0x0) {
LAB_14000d6ac:
      *param_3 = 0;
      uVar6 = 1;
    }
    else {
      if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
        sVar9 = (**(code **)(*plVar1 + 0x38))();
      }
      else {
        *piVar2 = *piVar2 + -1;
        psVar3 = *(short **)plVar1[7];
        *(short **)plVar1[7] = psVar3 + 1;
        sVar9 = *psVar3;
      }
      if (sVar9 == -1) goto LAB_14000d6ac;
      uVar6 = 0;
    }
    *(undefined1 *)(param_3 + 1) = uVar6;
  }
  else {
LAB_14000d6c1:
    if (bVar15 == 0) goto LAB_14000d6db;
LAB_14000d6c5:
    if (bVar15 == 10) goto LAB_14000d6db;
  }
LAB_14000d6cf:
  uVar18 = 0x16;
  if (bVar15 == 8) {
    uVar18 = 8;
  }
LAB_14000d6db:
  local_b8 = (char ***)0x0;
  uStack_b0 = 0;
  local_a8 = 1;
  local_a0 = 0xf;
  FUN_140028d10((undefined1 (*) [32])&local_b8,bVar7,1);
  local_b8._0_2_ = (ushort)(byte)local_b8;
  lVar16 = 0;
  cVar8 = FUN_1400106e0(param_3,local_c0);
  cVar5 = local_d8;
  if (cVar8 == '\0') {
    psVar3 = (short *)((longlong)param_3 + 10);
    do {
      if ((char)param_3[1] == '\0') {
        plVar1 = (longlong *)*param_3;
        if (plVar1 == (longlong *)0x0) {
LAB_14000d770:
          *param_3 = 0;
        }
        else {
          if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
            sVar9 = (**(code **)(*plVar1 + 0x30))();
          }
          else {
            sVar9 = **(short **)plVar1[7];
          }
          if (sVar9 == -1) goto LAB_14000d770;
          *psVar3 = sVar9;
        }
        *(undefined1 *)(param_3 + 1) = 1;
      }
      pauVar12 = FUN_140025aa0((undefined1 (*) [32])local_78,(undefined1 (*) [32])local_44,*psVar3);
      uVar13 = (longlong)pauVar12 - (longlong)local_78 >> 1;
      if (uVar13 < uVar18) {
        cVar5 = "0123456789ABCDEFabcdef-+Xx"[uVar13];
        *local_d0 = cVar5;
        if (((local_d7 != '\0') || (cVar5 != '0')) && (local_d0 < param_2 + 0x1f)) {
          local_d0 = local_d0 + 1;
          local_d7 = '\x01';
        }
        local_d8 = '\x01';
        ppppcVar17 = &local_b8;
        if (0xf < local_a0) {
          ppppcVar17 = (char ****)local_b8;
        }
        if (*(char *)((longlong)ppppcVar17 + lVar16) != '\x7f') {
          ppppcVar17 = &local_b8;
          if (0xf < local_a0) {
            ppppcVar17 = (char ****)local_b8;
          }
          *(char *)((longlong)ppppcVar17 + lVar16) =
               *(char *)((longlong)ppppcVar17 + lVar16) + '\x01';
        }
      }
      else {
        ppppcVar17 = &local_b8;
        if (0xf < local_a0) {
          ppppcVar17 = (char ****)local_b8;
        }
        if ((*(char *)((longlong)ppppcVar17 + lVar16) == '\0') || (local_d4 == 0)) break;
        if ((char)param_3[1] == '\0') {
          plVar1 = (longlong *)*param_3;
          if (plVar1 == (longlong *)0x0) {
LAB_14000d881:
            *param_3 = 0;
          }
          else {
            if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
              sVar9 = (**(code **)(*plVar1 + 0x30))(plVar1);
            }
            else {
              sVar9 = **(short **)plVar1[7];
            }
            if (sVar9 == -1) goto LAB_14000d881;
            *psVar3 = sVar9;
          }
          *(undefined1 *)(param_3 + 1) = 1;
        }
        if (*psVar3 != local_d4) break;
        if (local_a8 < local_a0) {
          ppppcVar17 = &local_b8;
          if (0xf < local_a0) {
            ppppcVar17 = (char ****)local_b8;
          }
          pcVar19 = (char *)((longlong)ppppcVar17 + local_a8);
          local_a8 = local_a8 + 1;
          pcVar19[0] = '\0';
          pcVar19[1] = '\0';
        }
        else {
          FUN_140008900(&local_b8,1,local_a8 & 0xffffffffffffff00,0);
        }
        lVar16 = lVar16 + 1;
      }
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000d917:
        *param_3 = 0;
        uVar6 = 1;
      }
      else {
        if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
          sVar9 = (**(code **)(*plVar1 + 0x38))();
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar4 = *(short **)plVar1[7];
          *(short **)plVar1[7] = psVar4 + 1;
          sVar9 = *psVar4;
        }
        if (sVar9 == -1) goto LAB_14000d917;
        uVar6 = 0;
      }
      *(undefined1 *)(param_3 + 1) = uVar6;
      cVar5 = FUN_1400106e0(param_3,local_c0);
    } while (cVar5 == '\0');
    pcVar19 = local_d0;
    param_2 = local_c8;
    cVar5 = local_d8;
    if (lVar16 != 0) {
      ppppcVar17 = &local_b8;
      if (0xf < local_a0) {
        ppppcVar17 = (char ****)local_b8;
      }
      cVar5 = '\0';
      if ('\0' < *(char *)((longlong)ppppcVar17 + lVar16)) {
        lVar16 = lVar16 + 1;
        cVar5 = local_d8;
      }
    }
  }
  ppppcVar17 = local_98;
  if (0xf < local_80) {
    ppppcVar17 = (char ****)local_98[0];
  }
  if (cVar5 != '\0') {
    while ((lVar16 != 0 && (cVar5 = *(char *)ppppcVar17, cVar5 != '\x7f'))) {
      lVar16 = lVar16 + -1;
      if (lVar16 == 0) {
        ppppcVar14 = &local_b8;
        if (0xf < local_a0) {
          ppppcVar14 = (char ****)local_b8;
        }
        if (cVar5 < *(char *)ppppcVar14) goto LAB_14000d9c8;
      }
      else {
        ppppcVar14 = &local_b8;
        if (0xf < local_a0) {
          ppppcVar14 = (char ****)local_b8;
        }
        if (cVar5 != *(char *)((longlong)ppppcVar14 + lVar16)) goto LAB_14000d9c8;
      }
      if ('\0' < *(char *)((longlong)ppppcVar17 + 1)) {
        ppppcVar17 = (char ****)((longlong)ppppcVar17 + 1);
      }
    }
    param_2 = pcVar19;
    if (local_d7 == '\0') {
      *pcVar19 = '0';
      param_2 = pcVar19 + 1;
    }
  }
LAB_14000d9c8:
  *param_2 = '\0';
  if (0xf < local_a0) {
    ppppcVar17 = (char ****)local_b8;
    if ((0xfff < local_a0 + 1) &&
       (ppppcVar17 = (char ****)local_b8[-1],
       (char *)0x1f < (char *)((longlong)local_b8 + (-8 - (longlong)ppppcVar17)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppcVar17);
  }
  local_a8 = 0;
  local_a0 = 0xf;
  local_b8 = (char ***)((ulonglong)local_b8 & 0xffffffffffffff00);
  if (0xf < local_80) {
    ppppcVar17 = (char ****)local_98[0];
    if ((0xfff < local_80 + 1) &&
       (ppppcVar17 = (char ****)local_98[0][-1],
       (char *)0x1f < (char *)((longlong)local_98[0] + (-8 - (longlong)ppppcVar17)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppcVar17);
  }
  return bVar15;
}

