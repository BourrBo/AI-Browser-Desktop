// FUN_14000c20c @ 14000c20c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8
FUN_14000c20c(undefined8 param_1,char *param_2,longlong *param_3,longlong *param_4,longlong param_5,
             uint *param_6)

{
  longlong *plVar1;
  int *piVar2;
  short *psVar3;
  short *psVar4;
  char cVar5;
  undefined1 uVar6;
  char cVar7;
  char cVar8;
  ushort uVar9;
  short sVar10;
  short sVar11;
  _Facet_base *p_Var12;
  undefined8 *puVar13;
  undefined1 (*pauVar14) [32];
  ulonglong uVar15;
  char ****ppppcVar16;
  char ****ppppcVar17;
  int iVar18;
  longlong lVar19;
  longlong *plVar20;
  char ****ppppcVar21;
  char *pcVar22;
  char *pcVar23;
  uint uVar24;
  uint uVar25;
  undefined1 auStack_128 [32];
  char local_108;
  char local_107;
  uint local_104;
  uint local_100;
  int local_fc;
  longlong *local_f8;
  char *local_f0;
  longlong *local_e8;
  _Facet_base *local_e0;
  longlong *local_d8;
  char *local_d0;
  uint *local_c8;
  char ***local_c0;
  undefined8 uStack_b8;
  ulonglong local_b0;
  ulonglong local_a8;
  char ***local_a0 [2];
  longlong local_90;
  ulonglong local_88;
  short local_80 [22];
  short local_54;
  short local_52;
  short local_50;
  short local_4e;
  short local_4c;
  short local_4a;
  undefined1 local_48 [8];
  ulonglong local_40;
  
  local_40 = DAT_140071348 ^ (ulonglong)auStack_128;
  local_c8 = param_6;
  plVar20 = *(longlong **)(*(longlong *)(param_5 + 0x40) + 8);
  local_f8 = param_4;
  local_d8 = plVar20;
  local_d0 = param_2;
  (**(code **)(*plVar20 + 8))(plVar20);
  p_Var12 = FUN_1400094a4((longlong)&local_e0);
  local_e0 = p_Var12;
  if ((plVar20 != (longlong *)0x0) &&
     (puVar13 = (undefined8 *)(**(code **)(*plVar20 + 0x10))(plVar20), puVar13 != (undefined8 *)0x0)
     ) {
    (**(code **)*puVar13)(puVar13,1);
  }
  (**(code **)(*(longlong *)p_Var12 + 0x28))(p_Var12,local_a0);
  plVar20 = *(longlong **)(*(longlong *)(param_5 + 0x40) + 8);
  local_e8 = plVar20;
  (**(code **)(*plVar20 + 8))(plVar20);
  p_Var12 = FUN_140002bf4((longlong)&local_f0);
  if ((plVar20 != (longlong *)0x0) &&
     (puVar13 = (undefined8 *)(**(code **)(*plVar20 + 0x10))(plVar20), puVar13 != (undefined8 *)0x0)
     ) {
    (**(code **)*puVar13)(puVar13,1);
  }
  lVar19 = 0;
  (**(code **)(*(longlong *)p_Var12 + 0x58))(p_Var12,"0123456789ABCDEFabcdef-+XxPp");
  plVar20 = local_f8;
  cVar7 = '\0';
  local_107 = cVar7;
  cVar5 = FUN_1400106e0(param_3,local_f8);
  if (cVar5 == '\0') {
    cVar5 = (char)param_3[1];
    if (cVar5 == '\0') {
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000c369:
        *param_3 = 0;
      }
      else {
        if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
          sVar11 = (**(code **)(*plVar1 + 0x30))();
        }
        else {
          sVar11 = **(short **)plVar1[7];
        }
        if (sVar11 == -1) goto LAB_14000c369;
        *(short *)((longlong)param_3 + 10) = sVar11;
      }
      *(undefined1 *)(param_3 + 1) = 1;
      cVar5 = '\x01';
    }
    sVar11 = *(short *)((longlong)param_3 + 10);
    if (sVar11 == local_52) {
      *param_2 = '+';
      param_2 = param_2 + 1;
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000c3c2:
        *param_3 = 0;
        cVar5 = '\x01';
      }
      else {
        if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
          sVar11 = (**(code **)(*plVar1 + 0x38))();
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar3 = *(short **)plVar1[7];
          *(short **)plVar1[7] = psVar3 + 1;
          sVar11 = *psVar3;
        }
        cVar5 = cVar7;
        if (sVar11 == -1) goto LAB_14000c3c2;
      }
      *(char *)(param_3 + 1) = cVar5;
    }
    else {
      if (cVar5 == '\0') {
        plVar1 = (longlong *)*param_3;
        if (plVar1 == (longlong *)0x0) {
LAB_14000c406:
          *param_3 = 0;
          sVar11 = *(short *)((longlong)param_3 + 10);
        }
        else {
          if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
            sVar11 = (**(code **)(*plVar1 + 0x30))();
          }
          else {
            sVar11 = **(short **)plVar1[7];
          }
          if (sVar11 == -1) goto LAB_14000c406;
          *(short *)((longlong)param_3 + 10) = sVar11;
        }
        *(undefined1 *)(param_3 + 1) = 1;
      }
      if (sVar11 == local_54) {
        *param_2 = '-';
        param_2 = param_2 + 1;
        plVar1 = (longlong *)*param_3;
        if (plVar1 != (longlong *)0x0) {
          if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
            sVar11 = (**(code **)(*plVar1 + 0x38))();
          }
          else {
            *piVar2 = *piVar2 + -1;
            psVar3 = *(short **)plVar1[7];
            *(short **)plVar1[7] = psVar3 + 1;
            sVar11 = *psVar3;
          }
          if (sVar11 != -1) {
            *(undefined1 *)(param_3 + 1) = 0;
            goto LAB_14000c465;
          }
        }
        *param_3 = 0;
        *(undefined1 *)(param_3 + 1) = 1;
      }
    }
  }
LAB_14000c465:
  param_2[0] = '0';
  param_2[1] = 'x';
  pcVar22 = param_2 + 2;
  uVar25 = 0;
  local_108 = cVar7;
  local_104 = 0;
  local_100 = 0;
  local_f0 = pcVar22;
  cVar5 = FUN_1400106e0(param_3,plVar20);
  if (cVar5 == '\0') {
    if ((char)param_3[1] == '\0') {
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000c4d3:
        *param_3 = 0;
      }
      else {
        if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
          sVar11 = (**(code **)(*plVar1 + 0x30))();
        }
        else {
          sVar11 = **(short **)plVar1[7];
        }
        if (sVar11 == -1) goto LAB_14000c4d3;
        *(short *)((longlong)param_3 + 10) = sVar11;
      }
      *(undefined1 *)(param_3 + 1) = 1;
    }
    if (*(short *)((longlong)param_3 + 10) == local_80[0]) {
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000c532:
        *param_3 = 0;
        cVar5 = '\x01';
      }
      else {
        if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
          sVar11 = (**(code **)(*plVar1 + 0x38))();
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar3 = *(short **)plVar1[7];
          *(short **)plVar1[7] = psVar3 + 1;
          sVar11 = *psVar3;
        }
        cVar5 = cVar7;
        if (sVar11 == -1) goto LAB_14000c532;
      }
      *(char *)(param_3 + 1) = cVar5;
      cVar5 = FUN_1400106e0(param_3,plVar20);
      if (cVar5 == '\0') {
        cVar5 = (char)param_3[1];
        if (cVar5 == '\0') {
          plVar1 = (longlong *)*param_3;
          if (plVar1 == (longlong *)0x0) {
LAB_14000c587:
            *param_3 = 0;
          }
          else {
            if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
              sVar11 = (**(code **)(*plVar1 + 0x30))();
            }
            else {
              sVar11 = **(short **)plVar1[7];
            }
            if (sVar11 == -1) goto LAB_14000c587;
            *(short *)((longlong)param_3 + 10) = sVar11;
          }
          *(undefined1 *)(param_3 + 1) = 1;
          cVar5 = '\x01';
        }
        sVar11 = *(short *)((longlong)param_3 + 10);
        if (sVar11 != local_4e) {
          if (cVar5 == '\0') {
            plVar1 = (longlong *)*param_3;
            if (plVar1 == (longlong *)0x0) {
LAB_14000c5d1:
              *param_3 = 0;
              sVar11 = *(short *)((longlong)param_3 + 10);
            }
            else {
              if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
                sVar11 = (**(code **)(*plVar1 + 0x30))();
              }
              else {
                sVar11 = **(short **)plVar1[7];
              }
              if (sVar11 == -1) goto LAB_14000c5d1;
              *(short *)((longlong)param_3 + 10) = sVar11;
            }
            *(undefined1 *)(param_3 + 1) = 1;
          }
          if (sVar11 != local_50) goto LAB_14000c62a;
        }
        plVar1 = (longlong *)*param_3;
        if (plVar1 == (longlong *)0x0) {
LAB_14000c620:
          *param_3 = 0;
          cVar7 = '\x01';
        }
        else {
          if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
            sVar11 = (**(code **)(*plVar1 + 0x38))();
          }
          else {
            *piVar2 = *piVar2 + -1;
            psVar3 = *(short **)plVar1[7];
            *(short **)plVar1[7] = psVar3 + 1;
            sVar11 = *psVar3;
          }
          if (sVar11 == -1) goto LAB_14000c620;
        }
        *(char *)(param_3 + 1) = cVar7;
      }
      else {
LAB_14000c62a:
        local_108 = '\x01';
      }
    }
  }
  iVar18 = 0x24;
  if (*param_6 == 1000000000) {
    iVar18 = 0x300;
  }
  ppppcVar21 = local_a0;
  if (0xf < local_88) {
    ppppcVar21 = (char ****)local_a0[0];
  }
  local_fc = iVar18;
  if ((byte)(*(char *)ppppcVar21 - 1U) < 0x7e) {
    if (local_90 != 0) {
      uVar9 = (**(code **)(*(longlong *)local_e0 + 0x20))();
      uVar25 = (uint)uVar9;
    }
    local_c0 = (char ***)0x0;
    uStack_b8 = 0;
    local_b0 = 1;
    local_a8 = 0xf;
    FUN_140028d10((undefined1 (*) [32])&local_c0,0,1);
    local_c0._0_2_ = (ushort)(byte)local_c0;
    cVar5 = FUN_1400106e0(param_3,plVar20);
    uVar15 = local_a8;
    ppppcVar16 = (char ****)local_c0;
    if (cVar5 == '\0') {
      psVar3 = (short *)((longlong)param_3 + 10);
      do {
        if ((char)param_3[1] == '\0') {
          plVar20 = (longlong *)*param_3;
          if (plVar20 == (longlong *)0x0) {
LAB_14000c706:
            *param_3 = 0;
          }
          else {
            if ((*(short **)plVar20[7] == (short *)0x0) || (*(int *)plVar20[10] < 1)) {
              sVar11 = (**(code **)(*plVar20 + 0x30))();
            }
            else {
              sVar11 = **(short **)plVar20[7];
            }
            if (sVar11 == -1) goto LAB_14000c706;
            *psVar3 = sVar11;
          }
          *(undefined1 *)(param_3 + 1) = 1;
        }
        pauVar14 = FUN_140025aa0((undefined1 (*) [32])local_80,(undefined1 (*) [32])local_48,*psVar3
                                );
        uVar15 = (longlong)pauVar14 - (longlong)local_80 >> 1;
        if (uVar15 < 0x16) {
          local_108 = '\x01';
          if ((int)local_100 < local_fc) {
            if ((uVar15 != 0) || (local_100 != 0)) {
              *pcVar22 = "0123456789ABCDEFabcdef-+XxPp"[uVar15];
              pcVar22 = pcVar22 + 1;
              local_100 = local_100 + 1;
              local_f0 = pcVar22;
            }
          }
          else {
            local_104 = local_104 + 1;
          }
          ppppcVar16 = &local_c0;
          if (0xf < local_a8) {
            ppppcVar16 = (char ****)local_c0;
          }
          if (*(char *)((longlong)ppppcVar16 + lVar19) != '\x7f') {
            ppppcVar16 = &local_c0;
            if (0xf < local_a8) {
              ppppcVar16 = (char ****)local_c0;
            }
            *(char *)((longlong)ppppcVar16 + lVar19) =
                 *(char *)((longlong)ppppcVar16 + lVar19) + '\x01';
          }
        }
        else {
          ppppcVar16 = &local_c0;
          if (0xf < local_a8) {
            ppppcVar16 = (char ****)local_c0;
          }
          if ((*(char *)((longlong)ppppcVar16 + lVar19) == '\0') || ((short)uVar25 == 0)) break;
          if ((char)param_3[1] == '\0') {
            plVar20 = (longlong *)*param_3;
            if (plVar20 == (longlong *)0x0) {
LAB_14000c80a:
              *param_3 = 0;
            }
            else {
              if ((*(short **)plVar20[7] == (short *)0x0) || (*(int *)plVar20[10] < 1)) {
                sVar11 = (**(code **)(*plVar20 + 0x30))();
              }
              else {
                sVar11 = **(short **)plVar20[7];
              }
              if (sVar11 == -1) goto LAB_14000c80a;
              *psVar3 = sVar11;
            }
            *(undefined1 *)(param_3 + 1) = 1;
          }
          if (*psVar3 != (short)uVar25) break;
          if (local_b0 < local_a8) {
            ppppcVar16 = &local_c0;
            if (0xf < local_a8) {
              ppppcVar16 = (char ****)local_c0;
            }
            pcVar23 = (char *)((longlong)ppppcVar16 + local_b0);
            local_b0 = local_b0 + 1;
            pcVar23[0] = '\0';
            pcVar23[1] = '\0';
          }
          else {
            FUN_140008900(&local_c0,1,(ulonglong)local_c0 & 0xffffffffffffff00,0);
          }
          lVar19 = lVar19 + 1;
        }
        plVar20 = (longlong *)*param_3;
        if (plVar20 == (longlong *)0x0) {
LAB_14000c89f:
          *param_3 = 0;
          uVar6 = 1;
        }
        else {
          if ((*(longlong *)plVar20[7] == 0) || (piVar2 = (int *)plVar20[10], *piVar2 < 1)) {
            sVar11 = (**(code **)(*plVar20 + 0x38))();
          }
          else {
            *piVar2 = *piVar2 + -1;
            psVar4 = *(short **)plVar20[7];
            *(short **)plVar20[7] = psVar4 + 1;
            sVar11 = *psVar4;
          }
          if (sVar11 == -1) goto LAB_14000c89f;
          uVar6 = 0;
        }
        *(undefined1 *)(param_3 + 1) = uVar6;
        cVar5 = FUN_1400106e0(param_3,local_f8);
      } while (cVar5 == '\0');
      uVar15 = local_a8;
      ppppcVar16 = (char ****)local_c0;
      if (lVar19 != 0) {
        ppppcVar17 = &local_c0;
        if (0xf < local_a8) {
          ppppcVar17 = (char ****)local_c0;
        }
        if ('\0' < *(char *)((longlong)ppppcVar17 + lVar19)) {
          lVar19 = lVar19 + 1;
          goto LAB_14000c8eb;
        }
LAB_14000c918:
        local_107 = '\x01';
      }
    }
    else {
LAB_14000c8eb:
      while ((lVar19 != 0 && (cVar5 = *(char *)ppppcVar21, cVar5 != '\x7f'))) {
        lVar19 = lVar19 + -1;
        if (lVar19 == 0) {
          ppppcVar17 = &local_c0;
          if (0xf < uVar15) {
            ppppcVar17 = ppppcVar16;
          }
          if (cVar5 < *(char *)ppppcVar17) goto LAB_14000c918;
        }
        else {
          ppppcVar17 = &local_c0;
          if (0xf < uVar15) {
            ppppcVar17 = ppppcVar16;
          }
          if (cVar5 != *(char *)((longlong)ppppcVar17 + lVar19)) goto LAB_14000c918;
        }
        if ('\0' < *(char *)((longlong)ppppcVar21 + 1)) {
          ppppcVar21 = (char ****)((longlong)ppppcVar21 + 1);
        }
      }
    }
    plVar20 = local_f8;
    iVar18 = local_fc;
    uVar24 = local_100;
    pcVar23 = local_f0;
    uVar25 = local_100;
    if (0xf < uVar15) {
      ppppcVar21 = ppppcVar16;
      if ((0xfff < uVar15 + 1) &&
         (ppppcVar21 = (char ****)ppppcVar16[-1],
         (char *)0x1f < (char *)((longlong)ppppcVar16 + (-8 - (longlong)ppppcVar21)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(ppppcVar21);
      plVar20 = local_f8;
      iVar18 = local_fc;
      uVar24 = local_100;
      pcVar23 = local_f0;
      uVar25 = local_100;
    }
  }
  else {
    cVar5 = FUN_1400106e0(param_3,plVar20);
    uVar24 = local_100;
    pcVar23 = local_f0;
    if (cVar5 == '\0') {
      do {
        if ((char)param_3[1] == '\0') {
          plVar20 = (longlong *)*param_3;
          if (plVar20 == (longlong *)0x0) {
LAB_14000ca55:
            *param_3 = 0;
          }
          else {
            if ((*(short **)plVar20[7] == (short *)0x0) || (*(int *)plVar20[10] < 1)) {
              sVar11 = (**(code **)(*plVar20 + 0x30))();
            }
            else {
              sVar11 = **(short **)plVar20[7];
            }
            if (sVar11 == -1) goto LAB_14000ca55;
            *(short *)((longlong)param_3 + 10) = sVar11;
          }
          *(undefined1 *)(param_3 + 1) = 1;
        }
        pauVar14 = FUN_140025aa0((undefined1 (*) [32])local_80,(undefined1 (*) [32])local_48,
                                 *(short *)((longlong)param_3 + 10));
        uVar15 = (longlong)pauVar14 - (longlong)local_80 >> 1;
        plVar20 = local_f8;
        uVar24 = uVar25;
        pcVar23 = pcVar22;
        if (0x15 < uVar15) break;
        if ((int)uVar25 < iVar18) {
          if ((uVar15 != 0) || (uVar25 != 0)) {
            *pcVar22 = "0123456789ABCDEFabcdef-+XxPp"[uVar15];
            pcVar22 = pcVar22 + 1;
            uVar25 = uVar25 + 1;
          }
        }
        else {
          local_104 = local_104 + 1;
        }
        local_108 = '\x01';
        plVar20 = (longlong *)*param_3;
        if (plVar20 == (longlong *)0x0) {
LAB_14000caf3:
          *param_3 = 0;
          uVar6 = 1;
        }
        else {
          if ((*(longlong *)plVar20[7] == 0) || (piVar2 = (int *)plVar20[10], *piVar2 < 1)) {
            sVar11 = (**(code **)(*plVar20 + 0x38))();
          }
          else {
            *piVar2 = *piVar2 + -1;
            psVar3 = *(short **)plVar20[7];
            *(short **)plVar20[7] = psVar3 + 1;
            sVar11 = *psVar3;
          }
          if (sVar11 == -1) goto LAB_14000caf3;
          uVar6 = 0;
        }
        *(undefined1 *)(param_3 + 1) = uVar6;
        cVar5 = FUN_1400106e0(param_3,local_f8);
        plVar20 = local_f8;
        uVar24 = uVar25;
        pcVar23 = pcVar22;
      } while (cVar5 == '\0');
    }
  }
  local_f0 = pcVar23;
  local_100 = uVar24;
  cVar5 = local_108;
  if ((local_108 != '\0') && (uVar25 == 0)) {
    *pcVar22 = '0';
    pcVar22 = pcVar22 + 1;
    local_f0 = pcVar22;
  }
  cVar7 = FUN_1400106e0(param_3,plVar20);
  if (cVar7 == '\0') {
    if ((char)param_3[1] == '\0') {
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000cb35:
        *param_3 = 0;
      }
      else {
        if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
          sVar11 = (**(code **)(*plVar1 + 0x30))();
        }
        else {
          sVar11 = **(short **)plVar1[7];
        }
        if (sVar11 == -1) goto LAB_14000cb35;
        *(short *)((longlong)param_3 + 10) = sVar11;
      }
      *(undefined1 *)(param_3 + 1) = 1;
    }
    sVar11 = *(short *)((longlong)param_3 + 10);
    sVar10 = (**(code **)(*(longlong *)local_e0 + 0x18))();
    if (sVar11 == sVar10) {
      puVar13 = (undefined8 *)FUN_14003a900();
      *pcVar22 = *(char *)*puVar13;
      pcVar22 = pcVar22 + 1;
      plVar1 = (longlong *)*param_3;
      local_f0 = pcVar22;
      if (plVar1 != (longlong *)0x0) {
        if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
          sVar11 = (**(code **)(*plVar1 + 0x38))();
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar3 = *(short **)plVar1[7];
          *(short **)plVar1[7] = psVar3 + 1;
          sVar11 = *psVar3;
        }
        if (sVar11 != -1) {
          *(undefined1 *)(param_3 + 1) = 0;
          goto LAB_14000cbb6;
        }
      }
      *param_3 = 0;
      *(undefined1 *)(param_3 + 1) = 1;
    }
  }
LAB_14000cbb6:
  if (uVar25 == 0) {
    cVar7 = FUN_1400106e0(param_3,plVar20);
    plVar1 = local_f8;
    uVar24 = local_104;
    if (cVar7 == '\0') {
      do {
        if ((char)param_3[1] == '\0') {
          plVar20 = (longlong *)*param_3;
          if (plVar20 == (longlong *)0x0) {
LAB_14000cc2b:
            *param_3 = 0;
          }
          else {
            if ((*(short **)plVar20[7] == (short *)0x0) || (*(int *)plVar20[10] < 1)) {
              sVar11 = (**(code **)(*plVar20 + 0x30))();
            }
            else {
              sVar11 = **(short **)plVar20[7];
            }
            if (sVar11 == -1) goto LAB_14000cc2b;
            *(short *)((longlong)param_3 + 10) = sVar11;
          }
          *(undefined1 *)(param_3 + 1) = 1;
        }
        plVar20 = local_f8;
        pcVar22 = local_f0;
        iVar18 = local_fc;
        uVar25 = local_100;
        if (*(short *)((longlong)param_3 + 10) != local_80[0]) break;
        uVar24 = uVar24 - 1;
        cVar5 = '\x01';
        plVar20 = (longlong *)*param_3;
        if (plVar20 == (longlong *)0x0) {
LAB_14000cc84:
          *param_3 = 0;
          uVar6 = 1;
        }
        else {
          if ((*(longlong *)plVar20[7] == 0) || (piVar2 = (int *)plVar20[10], *piVar2 < 1)) {
            sVar11 = (**(code **)(*plVar20 + 0x38))();
          }
          else {
            *piVar2 = *piVar2 + -1;
            psVar3 = *(short **)plVar20[7];
            *(short **)plVar20[7] = psVar3 + 1;
            sVar11 = *psVar3;
          }
          if (sVar11 == -1) goto LAB_14000cc84;
          uVar6 = 0;
        }
        *(undefined1 *)(param_3 + 1) = uVar6;
        cVar7 = FUN_1400106e0(param_3,plVar1);
        plVar20 = local_f8;
        pcVar22 = local_f0;
        iVar18 = local_fc;
        uVar25 = local_100;
      } while (cVar7 == '\0');
    }
    local_104 = uVar24;
    if ((int)local_104 < 0) {
      *pcVar22 = '0';
      pcVar22 = pcVar22 + 1;
      local_104 = local_104 + 1;
    }
  }
  cVar7 = FUN_1400106e0(param_3,plVar20);
  if (cVar7 == '\0') {
    cVar7 = cVar5;
    do {
      cVar5 = cVar7;
      if ((char)param_3[1] == '\0') {
        plVar20 = (longlong *)*param_3;
        if (plVar20 == (longlong *)0x0) {
LAB_14000cd34:
          *param_3 = 0;
        }
        else {
          if ((*(short **)plVar20[7] == (short *)0x0) || (*(int *)plVar20[10] < 1)) {
            sVar11 = (**(code **)(*plVar20 + 0x30))();
          }
          else {
            sVar11 = **(short **)plVar20[7];
          }
          if (sVar11 == -1) goto LAB_14000cd34;
          *(short *)((longlong)param_3 + 10) = sVar11;
        }
        *(undefined1 *)(param_3 + 1) = 1;
      }
      pauVar14 = FUN_140025aa0((undefined1 (*) [32])local_80,(undefined1 (*) [32])local_48,
                               *(short *)((longlong)param_3 + 10));
      uVar15 = (longlong)pauVar14 - (longlong)local_80 >> 1;
      plVar20 = local_f8;
      if (0x15 < uVar15) break;
      if ((int)uVar25 < iVar18) {
        *pcVar22 = "0123456789ABCDEFabcdef-+XxPp"[uVar15];
        pcVar22 = pcVar22 + 1;
        uVar25 = uVar25 + 1;
      }
      cVar5 = '\x01';
      plVar20 = (longlong *)*param_3;
      if (plVar20 == (longlong *)0x0) {
LAB_14000cdc6:
        *param_3 = 0;
        uVar6 = 1;
      }
      else {
        if ((*(longlong *)plVar20[7] == 0) || (piVar2 = (int *)plVar20[10], *piVar2 < 1)) {
          sVar11 = (**(code **)(*plVar20 + 0x38))();
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar3 = *(short **)plVar20[7];
          *(short **)plVar20[7] = psVar3 + 1;
          sVar11 = *psVar3;
        }
        if (sVar11 == -1) goto LAB_14000cdc6;
        uVar6 = 0;
      }
      *(undefined1 *)(param_3 + 1) = uVar6;
      cVar8 = FUN_1400106e0(param_3,local_f8);
      plVar20 = local_f8;
      cVar7 = '\x01';
    } while (cVar8 == '\0');
  }
  iVar18 = 0;
  pcVar23 = pcVar22;
  if ((cVar5 == '\0') || (cVar7 = FUN_1400106e0(param_3,plVar20), cVar7 != '\0'))
  goto LAB_14000d207;
  cVar7 = (char)param_3[1];
  if (cVar7 == '\0') {
    plVar1 = (longlong *)*param_3;
    if (plVar1 == (longlong *)0x0) {
LAB_14000ce48:
      *param_3 = 0;
    }
    else {
      if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
        sVar11 = (**(code **)(*plVar1 + 0x30))();
      }
      else {
        sVar11 = **(short **)plVar1[7];
      }
      if (sVar11 == -1) goto LAB_14000ce48;
      *(short *)((longlong)param_3 + 10) = sVar11;
    }
    *(undefined1 *)(param_3 + 1) = 1;
    cVar7 = '\x01';
  }
  sVar11 = *(short *)((longlong)param_3 + 10);
  if (sVar11 != local_4a) {
    if (cVar7 == '\0') {
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000ce96:
        *param_3 = 0;
        sVar11 = *(short *)((longlong)param_3 + 10);
      }
      else {
        if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
          sVar11 = (**(code **)(*plVar1 + 0x30))();
        }
        else {
          sVar11 = **(short **)plVar1[7];
        }
        if (sVar11 == -1) goto LAB_14000ce96;
        *(short *)((longlong)param_3 + 10) = sVar11;
      }
      *(undefined1 *)(param_3 + 1) = 1;
    }
    if (sVar11 != local_4c) {
LAB_14000d207:
      if ((local_107 != '\0') || (cVar5 == '\0')) {
        pcVar23 = local_d0;
      }
      *pcVar23 = '\0';
      *local_c8 = local_104;
      if (0xf < local_88) {
        ppppcVar21 = (char ****)local_a0[0];
        if ((0xfff < local_88 + 1) &&
           (ppppcVar21 = (char ****)local_a0[0][-1],
           (char *)0x1f < (char *)((longlong)local_a0[0] + (-8 - (longlong)ppppcVar21)))) {
                    /* WARNING: Subroutine does not return */
          FUN_14002d050();
        }
        thunk_FUN_14002d0c8(ppppcVar21);
      }
      return 0;
    }
  }
  *pcVar22 = 'p';
  pcVar23 = pcVar22 + 1;
  plVar1 = (longlong *)*param_3;
  cVar5 = '\0';
  if (plVar1 == (longlong *)0x0) {
LAB_14000cefd:
    *param_3 = 0;
    cVar7 = '\x01';
  }
  else {
    if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
      sVar11 = (**(code **)(*plVar1 + 0x38))();
    }
    else {
      *piVar2 = *piVar2 + -1;
      psVar3 = *(short **)plVar1[7];
      *(short **)plVar1[7] = psVar3 + 1;
      sVar11 = *psVar3;
    }
    cVar7 = cVar5;
    if (sVar11 == -1) goto LAB_14000cefd;
  }
  *(char *)(param_3 + 1) = cVar7;
  cVar7 = FUN_1400106e0(param_3,plVar20);
  if (cVar7 != '\0') goto LAB_14000d05a;
  cVar7 = (char)param_3[1];
  if (cVar7 == '\0') {
    plVar1 = (longlong *)*param_3;
    if (plVar1 == (longlong *)0x0) {
LAB_14000cf59:
      *param_3 = 0;
    }
    else {
      if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
        sVar11 = (**(code **)(*plVar1 + 0x30))();
      }
      else {
        sVar11 = **(short **)plVar1[7];
      }
      if (sVar11 == -1) goto LAB_14000cf59;
      *(short *)((longlong)param_3 + 10) = sVar11;
    }
    *(undefined1 *)(param_3 + 1) = 1;
    cVar7 = '\x01';
  }
  sVar11 = *(short *)((longlong)param_3 + 10);
  if (sVar11 != local_52) {
    if (cVar7 == '\0') {
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000cff9:
        *param_3 = 0;
        sVar11 = *(short *)((longlong)param_3 + 10);
      }
      else {
        if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
          sVar11 = (**(code **)(*plVar1 + 0x30))();
        }
        else {
          sVar11 = **(short **)plVar1[7];
        }
        if (sVar11 == -1) goto LAB_14000cff9;
        *(short *)((longlong)param_3 + 10) = sVar11;
      }
      *(undefined1 *)(param_3 + 1) = 1;
    }
    if (sVar11 == local_54) {
      *pcVar23 = '-';
      pcVar23 = pcVar22 + 2;
      plVar1 = (longlong *)*param_3;
      if (plVar1 != (longlong *)0x0) {
        if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
          sVar11 = (**(code **)(*plVar1 + 0x38))();
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar3 = *(short **)plVar1[7];
          *(short **)plVar1[7] = psVar3 + 1;
          sVar11 = *psVar3;
        }
        if (sVar11 != -1) {
          *(undefined1 *)(param_3 + 1) = 0;
          goto LAB_14000d05a;
        }
      }
      *param_3 = 0;
      *(undefined1 *)(param_3 + 1) = 1;
    }
    goto LAB_14000d05a;
  }
  *pcVar23 = '+';
  pcVar23 = pcVar22 + 2;
  plVar1 = (longlong *)*param_3;
  if (plVar1 == (longlong *)0x0) {
LAB_14000cfb4:
    *param_3 = 0;
    uVar6 = 1;
  }
  else {
    if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
      sVar11 = (**(code **)(*plVar1 + 0x38))();
    }
    else {
      *piVar2 = *piVar2 + -1;
      psVar3 = *(short **)plVar1[7];
      *(short **)plVar1[7] = psVar3 + 1;
      sVar11 = *psVar3;
    }
    if (sVar11 == -1) goto LAB_14000cfb4;
    uVar6 = 0;
  }
  *(undefined1 *)(param_3 + 1) = uVar6;
LAB_14000d05a:
  cVar7 = FUN_1400106e0(param_3,plVar20);
  if (cVar7 == '\0') {
    do {
      if ((char)param_3[1] == '\0') {
        plVar1 = (longlong *)*param_3;
        if (plVar1 == (longlong *)0x0) {
LAB_14000d0a7:
          *param_3 = 0;
        }
        else {
          if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
            sVar11 = (**(code **)(*plVar1 + 0x30))();
          }
          else {
            sVar11 = **(short **)plVar1[7];
          }
          if (sVar11 == -1) goto LAB_14000d0a7;
          *(short *)((longlong)param_3 + 10) = sVar11;
        }
        *(undefined1 *)(param_3 + 1) = 1;
      }
      if (*(short *)((longlong)param_3 + 10) != local_80[0]) {
        if (cVar5 == '\0') goto LAB_14000d126;
        break;
      }
      cVar5 = '\x01';
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000d0fb:
        *param_3 = 0;
        uVar6 = 1;
      }
      else {
        if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
          sVar11 = (**(code **)(*plVar1 + 0x38))();
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar3 = *(short **)plVar1[7];
          *(short **)plVar1[7] = psVar3 + 1;
          sVar11 = *psVar3;
        }
        if (sVar11 == -1) goto LAB_14000d0fb;
        uVar6 = 0;
      }
      *(undefined1 *)(param_3 + 1) = uVar6;
      cVar7 = FUN_1400106e0(param_3,plVar20);
    } while (cVar7 == '\0');
    *pcVar23 = '0';
    pcVar23 = pcVar23 + 1;
  }
LAB_14000d126:
  do {
    cVar7 = FUN_1400106e0(param_3,plVar20);
    if (cVar7 != '\0') goto LAB_14000d207;
    if ((char)param_3[1] == '\0') {
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000d173:
        *param_3 = 0;
      }
      else {
        if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
          sVar11 = (**(code **)(*plVar1 + 0x30))();
        }
        else {
          sVar11 = **(short **)plVar1[7];
        }
        if (sVar11 == -1) goto LAB_14000d173;
        *(short *)((longlong)param_3 + 10) = sVar11;
      }
      *(undefined1 *)(param_3 + 1) = 1;
    }
    pauVar14 = FUN_140025aa0((undefined1 (*) [32])local_80,(undefined1 (*) [32])local_48,
                             *(short *)((longlong)param_3 + 10));
    uVar15 = (longlong)pauVar14 - (longlong)local_80 >> 1;
    if (0x15 < uVar15) goto LAB_14000d207;
    if (iVar18 < 8) {
      *pcVar23 = "0123456789ABCDEFabcdef-+XxPp"[uVar15];
      pcVar23 = pcVar23 + 1;
      iVar18 = iVar18 + 1;
    }
    cVar5 = '\x01';
    plVar1 = (longlong *)*param_3;
    if (plVar1 == (longlong *)0x0) {
LAB_14000d1f7:
      *param_3 = 0;
      uVar6 = 1;
    }
    else {
      if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
        sVar11 = (**(code **)(*plVar1 + 0x38))();
      }
      else {
        *piVar2 = *piVar2 + -1;
        psVar3 = *(short **)plVar1[7];
        *(short **)plVar1[7] = psVar3 + 1;
        sVar11 = *psVar3;
      }
      if (sVar11 == -1) goto LAB_14000d1f7;
      uVar6 = 0;
    }
    *(undefined1 *)(param_3 + 1) = uVar6;
  } while( true );
}

