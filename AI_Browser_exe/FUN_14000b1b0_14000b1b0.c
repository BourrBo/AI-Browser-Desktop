// FUN_14000b1b0 @ 14000b1b0

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

ulonglong FUN_14000b1b0(undefined8 param_1,char *param_2,longlong *param_3,longlong *param_4,
                       longlong param_5,uint *param_6)

{
  longlong *plVar1;
  int *piVar2;
  short *psVar3;
  short *psVar4;
  bool bVar5;
  bool bVar6;
  bool bVar7;
  bool bVar8;
  char *pcVar9;
  char cVar10;
  undefined1 uVar11;
  short sVar12;
  short sVar13;
  int iVar14;
  ulonglong uVar15;
  _Facet_base *p_Var16;
  undefined8 *puVar17;
  _Facet_base *p_Var18;
  undefined1 (*pauVar19) [32];
  char *******pppppppcVar20;
  longlong lVar21;
  char *pcVar22;
  char *******pppppppcVar23;
  char *******pppppppcVar24;
  char *pcVar25;
  undefined1 auStackY_128 [32];
  uint local_f4;
  int local_ec;
  char *local_d8;
  char *local_c0;
  longlong *local_b8;
  uint *local_b0;
  char ******local_a8;
  undefined8 uStack_a0;
  ulonglong local_98;
  ulonglong local_90;
  char ******local_88 [2];
  longlong local_78;
  ulonglong local_70;
  short local_68 [10];
  short local_54;
  short local_52;
  short local_50;
  short local_4e;
  undefined1 local_4c [4];
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_128;
  local_b0 = param_6;
  if ((*(uint *)(param_5 + 0x18) & 0x3000) == 0x3000) {
    uVar15 = FUN_14000c20c(param_1,param_2,param_3,param_4,param_5,param_6);
    return uVar15;
  }
  plVar1 = *(longlong **)(*(longlong *)(param_5 + 0x40) + 8);
  local_b8 = plVar1;
  (**(code **)(*plVar1 + 8))(plVar1);
  p_Var16 = FUN_1400094a4((longlong)&local_c0);
  if ((plVar1 != (longlong *)0x0) &&
     (puVar17 = (undefined8 *)(**(code **)(*plVar1 + 0x10))(plVar1), puVar17 != (undefined8 *)0x0))
  {
    (**(code **)*puVar17)(puVar17,1);
  }
  (**(code **)(*(longlong *)p_Var16 + 0x28))(p_Var16,local_88);
  bVar7 = false;
  bVar8 = false;
  plVar1 = *(longlong **)(*(longlong *)(param_5 + 0x40) + 8);
  local_b8 = plVar1;
  (**(code **)(*plVar1 + 8))(plVar1);
  p_Var18 = FUN_140002bf4((longlong)&local_c0);
  if ((plVar1 != (longlong *)0x0) &&
     (puVar17 = (undefined8 *)(**(code **)(*plVar1 + 0x10))(plVar1), puVar17 != (undefined8 *)0x0))
  {
    (**(code **)*puVar17)(puVar17,1);
  }
  (**(code **)(*(longlong *)p_Var18 + 0x58))(p_Var18,"0123456789-+Ee");
  cVar10 = FUN_1400106e0(param_3,param_4);
  pcVar22 = param_2;
  if (cVar10 == '\0') {
    cVar10 = (char)param_3[1];
    if (cVar10 == '\0') {
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000b33c:
        *param_3 = 0;
      }
      else {
        if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
          sVar12 = (**(code **)(*plVar1 + 0x30))();
        }
        else {
          sVar12 = **(short **)plVar1[7];
        }
        if (sVar12 == -1) goto LAB_14000b33c;
        *(short *)((longlong)param_3 + 10) = sVar12;
      }
      *(undefined1 *)(param_3 + 1) = 1;
      cVar10 = '\x01';
    }
    sVar12 = *(short *)((longlong)param_3 + 10);
    if (sVar12 == local_52) {
      *param_2 = '+';
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000b39d:
        *param_3 = 0;
        uVar11 = 1;
      }
      else {
        if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
          sVar12 = (**(code **)(*plVar1 + 0x38))();
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar3 = *(short **)plVar1[7];
          *(short **)plVar1[7] = psVar3 + 1;
          sVar12 = *psVar3;
        }
        if (sVar12 == -1) goto LAB_14000b39d;
        uVar11 = 0;
      }
      *(undefined1 *)(param_3 + 1) = uVar11;
      pcVar22 = param_2 + 1;
    }
    else {
      if (cVar10 == '\0') {
        plVar1 = (longlong *)*param_3;
        if (plVar1 == (longlong *)0x0) {
LAB_14000b3e4:
          *param_3 = 0;
          sVar12 = *(short *)((longlong)param_3 + 10);
        }
        else {
          if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
            sVar12 = (**(code **)(*plVar1 + 0x30))();
          }
          else {
            sVar12 = **(short **)plVar1[7];
          }
          if (sVar12 == -1) goto LAB_14000b3e4;
          *(short *)((longlong)param_3 + 10) = sVar12;
        }
        *(undefined1 *)(param_3 + 1) = 1;
      }
      if (sVar12 == local_54) {
        *param_2 = '-';
        pcVar22 = param_2 + 1;
        plVar1 = (longlong *)*param_3;
        if (plVar1 != (longlong *)0x0) {
          if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
            sVar12 = (**(code **)(*plVar1 + 0x38))();
          }
          else {
            *piVar2 = *piVar2 + -1;
            psVar3 = *(short **)plVar1[7];
            *(short **)plVar1[7] = psVar3 + 1;
            sVar12 = *psVar3;
          }
          if (sVar12 != -1) {
            *(undefined1 *)(param_3 + 1) = 0;
            goto LAB_14000b44a;
          }
        }
        *param_3 = 0;
        *(undefined1 *)(param_3 + 1) = 1;
      }
    }
  }
LAB_14000b44a:
  *pcVar22 = '0';
  pcVar25 = pcVar22 + 1;
  bVar5 = false;
  local_ec = 0;
  local_f4 = 0;
  iVar14 = 0x24;
  if (*param_6 == 1000000000) {
    iVar14 = 0x300;
  }
  pppppppcVar24 = local_88;
  if (0xf < local_70) {
    pppppppcVar24 = (char *******)local_88[0];
  }
  local_d8 = pcVar25;
  local_c0 = pcVar22;
  if ((byte)(*(char *)pppppppcVar24 - 1U) < 0x7e) {
    if (local_78 == 0) {
      sVar12 = 0;
    }
    else {
      sVar12 = (**(code **)(*(longlong *)p_Var16 + 0x20))(p_Var16);
    }
    local_a8 = (char ******)0x0;
    uStack_a0 = 0;
    local_98 = 1;
    local_90 = 0xf;
    FUN_140028d10((undefined1 (*) [32])&local_a8,0,1);
    local_a8._0_2_ = (ushort)(byte)local_a8;
    lVar21 = 0;
    cVar10 = FUN_1400106e0(param_3,param_4);
    if (cVar10 == '\0') {
      psVar3 = (short *)((longlong)param_3 + 10);
      do {
        if ((char)param_3[1] == '\0') {
          plVar1 = (longlong *)*param_3;
          if (plVar1 == (longlong *)0x0) {
LAB_14000b54d:
            *param_3 = 0;
          }
          else {
            if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
              sVar13 = (**(code **)(*plVar1 + 0x30))();
            }
            else {
              sVar13 = **(short **)plVar1[7];
            }
            if (sVar13 == -1) goto LAB_14000b54d;
            *psVar3 = sVar13;
          }
          *(undefined1 *)(param_3 + 1) = 1;
        }
        pauVar19 = FUN_140025aa0((undefined1 (*) [32])local_68,(undefined1 (*) [32])local_4c,*psVar3
                                );
        uVar15 = (longlong)pauVar19 - (longlong)local_68 >> 1;
        if (uVar15 < 10) {
          bVar5 = true;
          if (local_ec < iVar14) {
            if ((uVar15 != 0) || (local_ec != 0)) {
              *pcVar25 = "0123456789-+Ee"[uVar15];
              pcVar25 = pcVar25 + 1;
              local_ec = local_ec + 1;
              local_d8 = pcVar25;
            }
          }
          else {
            local_f4 = local_f4 + 1;
            if (uVar15 != 0) {
              bVar8 = true;
            }
          }
          pppppppcVar20 = &local_a8;
          if (0xf < local_90) {
            pppppppcVar20 = (char *******)local_a8;
          }
          if (*(char *)((longlong)pppppppcVar20 + lVar21) != '\x7f') {
            pppppppcVar20 = &local_a8;
            if (0xf < local_90) {
              pppppppcVar20 = (char *******)local_a8;
            }
            *(char *)((longlong)pppppppcVar20 + lVar21) =
                 *(char *)((longlong)pppppppcVar20 + lVar21) + '\x01';
          }
        }
        else {
          pppppppcVar20 = &local_a8;
          if (0xf < local_90) {
            pppppppcVar20 = (char *******)local_a8;
          }
          if ((*(char *)((longlong)pppppppcVar20 + lVar21) == '\0') || (sVar12 == 0)) break;
          if ((char)param_3[1] == '\0') {
            plVar1 = (longlong *)*param_3;
            if (plVar1 == (longlong *)0x0) {
LAB_14000b665:
              *param_3 = 0;
            }
            else {
              if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
                sVar13 = (**(code **)(*plVar1 + 0x30))();
              }
              else {
                sVar13 = **(short **)plVar1[7];
              }
              if (sVar13 == -1) goto LAB_14000b665;
              *psVar3 = sVar13;
            }
            *(undefined1 *)(param_3 + 1) = 1;
          }
          if (*psVar3 != sVar12) break;
          if (local_98 < local_90) {
            pppppppcVar20 = &local_a8;
            if (0xf < local_90) {
              pppppppcVar20 = (char *******)local_a8;
            }
            pcVar22 = (char *)((longlong)pppppppcVar20 + local_98);
            local_98 = local_98 + 1;
            pcVar22[0] = '\0';
            pcVar22[1] = '\0';
          }
          else {
            FUN_140008900(&local_a8,1,(ulonglong)local_a8 & 0xffffffffffffff00,0);
          }
          lVar21 = lVar21 + 1;
        }
        plVar1 = (longlong *)*param_3;
        if (plVar1 == (longlong *)0x0) {
LAB_14000b704:
          *param_3 = 0;
          uVar11 = 1;
        }
        else {
          if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
            sVar13 = (**(code **)(*plVar1 + 0x38))();
          }
          else {
            *piVar2 = *piVar2 + -1;
            psVar4 = *(short **)plVar1[7];
            *(short **)plVar1[7] = psVar4 + 1;
            sVar13 = *psVar4;
          }
          if (sVar13 == -1) goto LAB_14000b704;
          uVar11 = 0;
        }
        *(undefined1 *)(param_3 + 1) = uVar11;
        cVar10 = FUN_1400106e0(param_3,param_4);
      } while (cVar10 == '\0');
      if (lVar21 != 0) {
        pppppppcVar20 = &local_a8;
        if (0xf < local_90) {
          pppppppcVar20 = (char *******)local_a8;
        }
        uVar15 = local_90;
        pppppppcVar23 = (char *******)local_a8;
        if ('\0' < *(char *)((longlong)pppppppcVar20 + lVar21)) {
          lVar21 = lVar21 + 1;
          goto LAB_14000b763;
        }
        bVar7 = true;
LAB_14000b794:
        if (0xf < uVar15) {
          pppppppcVar24 = pppppppcVar23;
          if ((0xfff < uVar15 + 1) &&
             (pppppppcVar24 = (char *******)pppppppcVar23[-1],
             (char *)0x1f < (char *)((longlong)pppppppcVar23 + (-8 - (longlong)pppppppcVar24)))) {
                    /* WARNING: Subroutine does not return */
            FUN_14002d050();
          }
          thunk_FUN_14002d0c8(pppppppcVar24);
        }
        goto LAB_14000b7dd;
      }
    }
    lVar21 = 0;
    uVar15 = local_90;
    pppppppcVar23 = (char *******)local_a8;
LAB_14000b763:
    do {
      if ((lVar21 == 0) || (cVar10 = *(char *)pppppppcVar24, cVar10 == '\x7f')) goto LAB_14000b794;
      lVar21 = lVar21 + -1;
      if (lVar21 == 0) {
        pppppppcVar20 = &local_a8;
        if (0xf < uVar15) {
          pppppppcVar20 = pppppppcVar23;
        }
        if (cVar10 < *(char *)pppppppcVar20) goto LAB_14000b78f;
      }
      else {
        pppppppcVar20 = &local_a8;
        if (0xf < uVar15) {
          pppppppcVar20 = pppppppcVar23;
        }
        if (cVar10 != *(char *)((longlong)pppppppcVar20 + lVar21)) {
LAB_14000b78f:
          bVar7 = true;
          goto LAB_14000b794;
        }
      }
      if ('\0' < *(char *)((longlong)pppppppcVar24 + 1)) {
        pppppppcVar24 = (char *******)((longlong)pppppppcVar24 + 1);
      }
    } while( true );
  }
  cVar10 = FUN_1400106e0(param_3,param_4);
  if (cVar10 == '\0') {
    local_ec = 0;
    do {
      if ((char)param_3[1] == '\0') {
        plVar1 = (longlong *)*param_3;
        if (plVar1 == (longlong *)0x0) {
LAB_14000b8d1:
          *param_3 = 0;
        }
        else {
          if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
            sVar12 = (**(code **)(*plVar1 + 0x30))();
          }
          else {
            sVar12 = **(short **)plVar1[7];
          }
          if (sVar12 == -1) goto LAB_14000b8d1;
          *(short *)((longlong)param_3 + 10) = sVar12;
        }
        *(undefined1 *)(param_3 + 1) = 1;
      }
      pauVar19 = FUN_140025aa0((undefined1 (*) [32])local_68,(undefined1 (*) [32])local_4c,
                               *(short *)((longlong)param_3 + 10));
      uVar15 = (longlong)pauVar19 - (longlong)local_68 >> 1;
      local_d8 = pcVar25;
      if (9 < uVar15) break;
      if (local_ec < iVar14) {
        if ((uVar15 != 0) || (local_ec != 0)) {
          *pcVar25 = "0123456789-+Ee"[uVar15];
          pcVar25 = pcVar25 + 1;
          local_ec = local_ec + 1;
        }
      }
      else {
        local_f4 = local_f4 + 1;
        if (uVar15 != 0) {
          bVar8 = true;
        }
      }
      bVar5 = true;
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000b996:
        *param_3 = 0;
        uVar11 = 1;
      }
      else {
        if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
          sVar12 = (**(code **)(*plVar1 + 0x38))();
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar3 = *(short **)plVar1[7];
          *(short **)plVar1[7] = psVar3 + 1;
          sVar12 = *psVar3;
        }
        if (sVar12 == -1) goto LAB_14000b996;
        uVar11 = 0;
      }
      *(undefined1 *)(param_3 + 1) = uVar11;
      cVar10 = FUN_1400106e0(param_3,param_4);
      local_d8 = pcVar25;
    } while (cVar10 == '\0');
  }
LAB_14000b7dd:
  cVar10 = FUN_1400106e0(param_3,param_4);
  if (cVar10 == '\0') {
    sVar12 = (**(code **)(*(longlong *)p_Var16 + 0x18))(p_Var16);
    if ((char)param_3[1] == '\0') {
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000b9dd:
        *param_3 = 0;
      }
      else {
        if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
          sVar13 = (**(code **)(*plVar1 + 0x30))(plVar1);
        }
        else {
          sVar13 = **(short **)plVar1[7];
        }
        if (sVar13 == -1) goto LAB_14000b9dd;
        *(short *)((longlong)param_3 + 10) = sVar13;
      }
      *(undefined1 *)(param_3 + 1) = 1;
    }
    if (*(short *)((longlong)param_3 + 10) == sVar12) {
      puVar17 = (undefined8 *)FUN_14003a900();
      *pcVar25 = *(char *)*puVar17;
      pcVar25 = pcVar25 + 1;
      plVar1 = (longlong *)*param_3;
      local_d8 = pcVar25;
      if (plVar1 != (longlong *)0x0) {
        if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
          sVar12 = (**(code **)(*plVar1 + 0x38))();
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar3 = *(short **)plVar1[7];
          *(short **)plVar1[7] = psVar3 + 1;
          sVar12 = *psVar3;
        }
        if (sVar12 != -1) {
          *(undefined1 *)(param_3 + 1) = 0;
          goto LAB_14000ba5d;
        }
      }
      *param_3 = 0;
      *(undefined1 *)(param_3 + 1) = 1;
    }
  }
LAB_14000ba5d:
  if ((*local_b0 != 1000000000) && (local_ec == 0)) {
    cVar10 = FUN_1400106e0(param_3,param_4);
    if (cVar10 == '\0') {
      do {
        if ((char)param_3[1] == '\0') {
          plVar1 = (longlong *)*param_3;
          if (plVar1 == (longlong *)0x0) {
LAB_14000badb:
            *param_3 = 0;
          }
          else {
            if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
              sVar12 = (**(code **)(*plVar1 + 0x30))();
            }
            else {
              sVar12 = **(short **)plVar1[7];
            }
            if (sVar12 == -1) goto LAB_14000badb;
            *(short *)((longlong)param_3 + 10) = sVar12;
          }
          *(undefined1 *)(param_3 + 1) = 1;
        }
        pcVar25 = local_d8;
        if (*(short *)((longlong)param_3 + 10) != local_68[0]) break;
        local_f4 = local_f4 - 1;
        bVar5 = true;
        plVar1 = (longlong *)*param_3;
        if (plVar1 == (longlong *)0x0) {
LAB_14000bb37:
          *param_3 = 0;
          uVar11 = 1;
        }
        else {
          if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
            sVar12 = (**(code **)(*plVar1 + 0x38))();
          }
          else {
            *piVar2 = *piVar2 + -1;
            psVar3 = *(short **)plVar1[7];
            *(short **)plVar1[7] = psVar3 + 1;
            sVar12 = *psVar3;
          }
          if (sVar12 == -1) goto LAB_14000bb37;
          uVar11 = 0;
        }
        *(undefined1 *)(param_3 + 1) = uVar11;
        cVar10 = FUN_1400106e0(param_3,param_4);
      } while (cVar10 == '\0');
    }
    if ((int)local_f4 < 0) {
      *pcVar25 = '0';
      pcVar25 = pcVar25 + 1;
      local_f4 = local_f4 + 1;
    }
  }
  cVar10 = FUN_1400106e0(param_3,param_4);
  if (cVar10 == '\0') {
    do {
      if ((char)param_3[1] == '\0') {
        plVar1 = (longlong *)*param_3;
        if (plVar1 == (longlong *)0x0) {
LAB_14000bbd7:
          *param_3 = 0;
        }
        else {
          if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
            sVar12 = (**(code **)(*plVar1 + 0x30))();
          }
          else {
            sVar12 = **(short **)plVar1[7];
          }
          if (sVar12 == -1) goto LAB_14000bbd7;
          *(short *)((longlong)param_3 + 10) = sVar12;
        }
        *(undefined1 *)(param_3 + 1) = 1;
      }
      pauVar19 = FUN_140025aa0((undefined1 (*) [32])local_68,(undefined1 (*) [32])local_4c,
                               *(short *)((longlong)param_3 + 10));
      uVar15 = (longlong)pauVar19 - (longlong)local_68 >> 1;
      if (9 < uVar15) break;
      if (local_ec < iVar14) {
        *pcVar25 = "0123456789-+Ee"[uVar15];
        pcVar25 = pcVar25 + 1;
        local_ec = local_ec + 1;
      }
      else if (uVar15 != 0) {
        bVar8 = true;
      }
      bVar5 = true;
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000bc87:
        *param_3 = 0;
        uVar11 = 1;
      }
      else {
        if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
          sVar12 = (**(code **)(*plVar1 + 0x38))();
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar3 = *(short **)plVar1[7];
          *(short **)plVar1[7] = psVar3 + 1;
          sVar12 = *psVar3;
        }
        if (sVar12 == -1) goto LAB_14000bc87;
        uVar11 = 0;
      }
      *(undefined1 *)(param_3 + 1) = uVar11;
      cVar10 = FUN_1400106e0(param_3,param_4);
    } while (cVar10 == '\0');
  }
  pcVar9 = local_c0;
  iVar14 = 0;
  bVar6 = false;
  pcVar22 = pcVar25;
  if (bVar8) {
    while (pcVar22 = pcVar22 + -1, pcVar22 != pcVar9) {
      puVar17 = (undefined8 *)FUN_14003a900();
      cVar10 = *pcVar22;
      if (cVar10 != *(char *)*puVar17) {
        if (cVar10 != '9') {
          *pcVar22 = cVar10 + '\x01';
          if (pcVar22 != pcVar9) goto LAB_14000bd00;
          break;
        }
        *pcVar22 = '0';
      }
    }
    *pcVar22 = '1';
    local_f4 = local_f4 + 1;
  }
LAB_14000bd00:
  if ((!bVar5) || (cVar10 = FUN_1400106e0(param_3,param_4), cVar10 != '\0')) goto LAB_14000c18a;
  cVar10 = (char)param_3[1];
  if (cVar10 == '\0') {
    plVar1 = (longlong *)*param_3;
    if (plVar1 == (longlong *)0x0) {
LAB_14000bd60:
      *param_3 = 0;
    }
    else {
      if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
        sVar12 = (**(code **)(*plVar1 + 0x30))();
      }
      else {
        sVar12 = **(short **)plVar1[7];
      }
      if (sVar12 == -1) goto LAB_14000bd60;
      *(short *)((longlong)param_3 + 10) = sVar12;
    }
    *(undefined1 *)(param_3 + 1) = 1;
    cVar10 = '\x01';
  }
  sVar12 = *(short *)((longlong)param_3 + 10);
  if (sVar12 != local_4e) {
    if (cVar10 == '\0') {
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000bdb0:
        *param_3 = 0;
        sVar12 = *(short *)((longlong)param_3 + 10);
      }
      else {
        if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
          sVar12 = (**(code **)(*plVar1 + 0x30))();
        }
        else {
          sVar12 = **(short **)plVar1[7];
        }
        if (sVar12 == -1) goto LAB_14000bdb0;
        *(short *)((longlong)param_3 + 10) = sVar12;
      }
      *(undefined1 *)(param_3 + 1) = 1;
    }
    if (sVar12 != local_50) goto LAB_14000c18a;
  }
  *pcVar25 = 'e';
  pcVar22 = pcVar25 + 1;
  plVar1 = (longlong *)*param_3;
  if (plVar1 == (longlong *)0x0) {
LAB_14000be11:
    *param_3 = 0;
    uVar11 = 1;
  }
  else {
    if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
      sVar12 = (**(code **)(*plVar1 + 0x38))();
    }
    else {
      *piVar2 = *piVar2 + -1;
      psVar3 = *(short **)plVar1[7];
      *(short **)plVar1[7] = psVar3 + 1;
      sVar12 = *psVar3;
    }
    if (sVar12 == -1) goto LAB_14000be11;
    uVar11 = 0;
  }
  *(undefined1 *)(param_3 + 1) = uVar11;
  cVar10 = FUN_1400106e0(param_3,param_4);
  if (cVar10 == '\0') {
    cVar10 = (char)param_3[1];
    if (cVar10 == '\0') {
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000be72:
        *param_3 = 0;
      }
      else {
        if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
          sVar12 = (**(code **)(*plVar1 + 0x30))();
        }
        else {
          sVar12 = **(short **)plVar1[7];
        }
        if (sVar12 == -1) goto LAB_14000be72;
        *(short *)((longlong)param_3 + 10) = sVar12;
      }
      cVar10 = '\x01';
      *(undefined1 *)(param_3 + 1) = 1;
    }
    sVar12 = *(short *)((longlong)param_3 + 10);
    if (sVar12 == local_52) {
      *pcVar22 = '+';
      pcVar22 = pcVar25 + 2;
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000bee6:
        *param_3 = 0;
        uVar11 = 1;
      }
      else {
        if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
          sVar12 = (**(code **)(*plVar1 + 0x38))();
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar3 = *(short **)plVar1[7];
          *(short **)plVar1[7] = psVar3 + 1;
          sVar12 = *psVar3;
        }
        if (sVar12 == -1) goto LAB_14000bee6;
        uVar11 = 0;
      }
      *(undefined1 *)(param_3 + 1) = uVar11;
    }
    else {
      if (cVar10 == '\0') {
        plVar1 = (longlong *)*param_3;
        if (plVar1 == (longlong *)0x0) {
LAB_14000bf30:
          *param_3 = 0;
          sVar12 = *(short *)((longlong)param_3 + 10);
        }
        else {
          if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
            sVar12 = (**(code **)(*plVar1 + 0x30))();
          }
          else {
            sVar12 = **(short **)plVar1[7];
          }
          if (sVar12 == -1) goto LAB_14000bf30;
          *(short *)((longlong)param_3 + 10) = sVar12;
        }
        *(undefined1 *)(param_3 + 1) = 1;
      }
      if (sVar12 == local_54) {
        *pcVar22 = '-';
        pcVar22 = pcVar25 + 2;
        plVar1 = (longlong *)*param_3;
        if (plVar1 != (longlong *)0x0) {
          if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
            sVar12 = (**(code **)(*plVar1 + 0x38))();
          }
          else {
            *piVar2 = *piVar2 + -1;
            psVar3 = *(short **)plVar1[7];
            *(short **)plVar1[7] = psVar3 + 1;
            sVar12 = *psVar3;
          }
          if (sVar12 != -1) {
            *(undefined1 *)(param_3 + 1) = 0;
            goto LAB_14000bfa1;
          }
        }
        *param_3 = 0;
        *(undefined1 *)(param_3 + 1) = 1;
      }
    }
  }
LAB_14000bfa1:
  cVar10 = FUN_1400106e0(param_3,param_4);
  if (cVar10 == '\0') {
    do {
      if ((char)param_3[1] == '\0') {
        plVar1 = (longlong *)*param_3;
        if (plVar1 == (longlong *)0x0) {
LAB_14000bff2:
          *param_3 = 0;
        }
        else {
          if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
            sVar12 = (**(code **)(*plVar1 + 0x30))();
          }
          else {
            sVar12 = **(short **)plVar1[7];
          }
          if (sVar12 == -1) goto LAB_14000bff2;
          *(short *)((longlong)param_3 + 10) = sVar12;
        }
        *(undefined1 *)(param_3 + 1) = 1;
      }
      if (*(short *)((longlong)param_3 + 10) != local_68[0]) {
        if (!bVar6) goto LAB_14000c089;
        break;
      }
      bVar6 = true;
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000c05e:
        *param_3 = 0;
        uVar11 = 1;
      }
      else {
        if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
          sVar12 = (**(code **)(*plVar1 + 0x38))();
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar3 = *(short **)plVar1[7];
          *(short **)plVar1[7] = psVar3 + 1;
          sVar12 = *psVar3;
        }
        if (sVar12 == -1) goto LAB_14000c05e;
        uVar11 = 0;
      }
      *(undefined1 *)(param_3 + 1) = uVar11;
      cVar10 = FUN_1400106e0(param_3,param_4);
    } while (cVar10 == '\0');
    *pcVar22 = '0';
    pcVar22 = pcVar22 + 1;
  }
LAB_14000c089:
  cVar10 = FUN_1400106e0(param_3,param_4);
  pcVar25 = pcVar22;
  bVar5 = bVar6;
  while (cVar10 == '\0') {
    if ((char)param_3[1] == '\0') {
      plVar1 = (longlong *)*param_3;
      if (plVar1 == (longlong *)0x0) {
LAB_14000c0e0:
        *param_3 = 0;
      }
      else {
        if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
          sVar12 = (**(code **)(*plVar1 + 0x30))();
        }
        else {
          sVar12 = **(short **)plVar1[7];
        }
        if (sVar12 == -1) goto LAB_14000c0e0;
        *(short *)((longlong)param_3 + 10) = sVar12;
      }
      *(undefined1 *)(param_3 + 1) = 1;
    }
    pauVar19 = FUN_140025aa0((undefined1 (*) [32])local_68,(undefined1 (*) [32])local_4c,
                             *(short *)((longlong)param_3 + 10));
    uVar15 = (longlong)pauVar19 - (longlong)local_68 >> 1;
    if (9 < uVar15) break;
    if (iVar14 < 8) {
      *pcVar25 = "0123456789-+Ee"[uVar15];
      pcVar25 = pcVar25 + 1;
      iVar14 = iVar14 + 1;
    }
    plVar1 = (longlong *)*param_3;
    if (plVar1 == (longlong *)0x0) {
LAB_14000c169:
      *param_3 = 0;
      uVar11 = 1;
    }
    else {
      if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
        sVar12 = (**(code **)(*plVar1 + 0x38))();
      }
      else {
        *piVar2 = *piVar2 + -1;
        psVar3 = *(short **)plVar1[7];
        *(short **)plVar1[7] = psVar3 + 1;
        sVar12 = *psVar3;
      }
      if (sVar12 == -1) goto LAB_14000c169;
      uVar11 = 0;
    }
    *(undefined1 *)(param_3 + 1) = uVar11;
    cVar10 = FUN_1400106e0(param_3,param_4);
    bVar5 = true;
  }
LAB_14000c18a:
  if ((bVar7) || (!bVar5)) {
    pcVar25 = param_2;
  }
  *pcVar25 = '\0';
  if (0xf < local_70) {
    pppppppcVar24 = (char *******)local_88[0];
    if ((0xfff < local_70 + 1) &&
       (pppppppcVar24 = (char *******)local_88[0][-1],
       (char *)0x1f < (char *)((longlong)local_88[0] + (-8 - (longlong)pppppppcVar24)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pppppppcVar24);
  }
  return (ulonglong)local_f4;
}

