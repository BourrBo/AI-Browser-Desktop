// FUN_140012498 @ 140012498

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Type propagation algorithm not settling */

uint FUN_140012498(longlong param_1)

{
  byte *pbVar1;
  undefined8 uVar2;
  longlong lVar3;
  int iVar4;
  ulonglong uVar5;
  char *******pppppppcVar6;
  ulonglong uVar7;
  char *pcVar8;
  uint uVar9;
  undefined1 auStack_98 [32];
  longlong *local_78;
  byte *local_70;
  undefined1 *local_68;
  byte **local_60;
  byte local_58;
  undefined1 local_57 [7];
  longlong local_50;
  byte *local_48;
  char *******local_40;
  undefined8 uStack_38;
  ulonglong local_30;
  ulonglong local_28;
  ulonglong local_20;
  
  local_20 = DAT_140071348 ^ (ulonglong)auStack_98;
  uVar5 = **(ulonglong **)(param_1 + 0x38);
  if (uVar5 != 0) {
    iVar4 = **(int **)(param_1 + 0x50);
    if (uVar5 < uVar5 + (longlong)iVar4) {
      **(int **)(param_1 + 0x50) = iVar4 + -1;
      pbVar1 = (byte *)**(longlong **)(param_1 + 0x38);
      **(longlong **)(param_1 + 0x38) = (longlong)(pbVar1 + 1);
      return (uint)*pbVar1;
    }
  }
  if (*(longlong *)(param_1 + 0x80) == 0) {
    uVar9 = 0xffffffff;
  }
  else {
    if (**(longlong **)(param_1 + 0x18) == param_1 + 0x70) {
      uVar2 = *(undefined8 *)(param_1 + 0x90);
      lVar3 = *(longlong *)(param_1 + 0x88);
      **(longlong **)(param_1 + 0x18) = lVar3;
      **(longlong **)(param_1 + 0x38) = lVar3;
      **(int **)(param_1 + 0x50) = (int)uVar2 - (int)lVar3;
    }
    if (*(longlong *)(param_1 + 0x68) != 0) {
      uStack_38 = 0;
      local_30 = 0;
      local_28 = 0xf;
      local_40 = (char *******)0x0;
      uVar5 = FUN_140034084(*(FILE **)(param_1 + 0x80));
      uVar9 = 0xffffffff;
      while( true ) {
        uVar7 = local_30;
        if ((int)uVar5 == -1) goto LAB_1400126d3;
        if (local_30 < local_28) {
          pppppppcVar6 = (char *******)&local_40;
          if (0xf < local_28) {
            pppppppcVar6 = local_40;
          }
          pcVar8 = (char *)((longlong)pppppppcVar6 + local_30);
          local_30 = local_30 + 1;
          *pcVar8 = (char)uVar5;
          *(char *)((longlong)pppppppcVar6 + uVar7 + 1) = '\0';
        }
        else {
          FUN_140008900(&local_40,1,0,(char)uVar5);
        }
        pppppppcVar6 = (char *******)&local_40;
        if (0xf < local_28) {
          pppppppcVar6 = local_40;
        }
        local_60 = &local_48;
        local_68 = local_57;
        local_70 = &local_58;
        local_78 = &local_50;
        iVar4 = (**(code **)(**(longlong **)(param_1 + 0x68) + 0x30))
                          (*(longlong **)(param_1 + 0x68),param_1 + 0x74,pppppppcVar6,
                           (char *)((longlong)pppppppcVar6 + local_30));
        if ((iVar4 != 0) && (iVar4 != 1)) {
          if (iVar4 == 3) {
            pppppppcVar6 = (char *******)&local_40;
            if (0xf < local_28) {
              pppppppcVar6 = local_40;
            }
            uVar9 = (uint)*(char *)pppppppcVar6;
          }
          goto LAB_1400126d3;
        }
        if (local_48 != &local_58) break;
        pppppppcVar6 = (char *******)&local_40;
        if (0xf < local_28) {
          pppppppcVar6 = local_40;
        }
        uVar5 = local_50 - (longlong)pppppppcVar6;
        if (local_30 < (ulonglong)(local_50 - (longlong)pppppppcVar6)) {
          uVar5 = local_30;
        }
        pppppppcVar6 = (char *******)&local_40;
        if (0xf < local_28) {
          pppppppcVar6 = local_40;
        }
        uVar7 = local_30 - uVar5;
        FUN_140027850(pppppppcVar6,(undefined8 *)((longlong)pppppppcVar6 + uVar5),uVar7 + 1);
        local_30 = uVar7;
        uVar5 = FUN_140034084(*(FILE **)(param_1 + 0x80));
      }
      pppppppcVar6 = (char *******)&local_40;
      if (0xf < local_28) {
        pppppppcVar6 = local_40;
      }
      pcVar8 = (char *)((longlong)pppppppcVar6 + (local_30 - local_50));
      while (0 < (longlong)pcVar8) {
        pcVar8 = pcVar8 + -1;
        ungetc((int)pcVar8[local_50],*(FILE **)(param_1 + 0x80));
      }
      uVar9 = (uint)local_58;
LAB_1400126d3:
      if (local_28 < 0x10) {
        return uVar9;
      }
      pppppppcVar6 = local_40;
      if ((0xfff < local_28 + 1) &&
         (pppppppcVar6 = (char *******)local_40[-1],
         (char *)0x1f < (char *)((longlong)local_40 + (-8 - (longlong)pppppppcVar6)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pppppppcVar6);
      return uVar9;
    }
    uVar5 = FUN_140034084(*(FILE **)(param_1 + 0x80));
    uVar9 = 0xffffffff;
    if ((int)uVar5 != -1) {
      uVar9 = (uint)(byte)uVar5;
    }
  }
  return uVar9;
}

