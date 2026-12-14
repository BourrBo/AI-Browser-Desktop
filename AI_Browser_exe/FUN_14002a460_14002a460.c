// FUN_14002a460 @ 14002a460

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_14002a460(EHExceptionRecord *param_1,__uint64 *param_2,_CONTEXT *param_3,
                  _xDISPATCHER_CONTEXT *param_4,FuncInfo4 *param_5,uchar param_6,int param_7,
                  __uint64 *param_8)

{
  int iVar1;
  undefined4 uVar2;
  _s_ESTypeList *p_Var3;
  char cVar4;
  uchar uVar5;
  byte bVar6;
  int iVar7;
  int iVar8;
  longlong lVar9;
  longlong lVar10;
  int *piVar11;
  uint uVar12;
  byte *pbVar13;
  byte *pbVar14;
  int iVar15;
  undefined1 auStackY_1c8 [32];
  uchar local_168;
  uint local_164;
  uint local_160;
  int local_140;
  int iStack_13c;
  uint uStack_138;
  undefined4 uStack_134;
  __uint64 *local_128;
  int local_120;
  int iStack_11c;
  uint uStack_118;
  undefined4 uStack_114;
  uint local_108;
  undefined8 local_100;
  undefined8 uStack_f8;
  undefined8 local_f0;
  undefined8 uStack_e8;
  undefined8 local_e0;
  int local_d8 [12];
  uint local_a8 [6];
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 local_70;
  ulonglong local_58;
  
  local_58 = DAT_140071348 ^ (ulonglong)auStackY_1c8;
  local_128 = param_8;
  local_168 = '\0';
  iVar7 = FUN_1400296f8((longlong)param_5,(ulonglong *)param_4);
  if (*(int *)(param_4 + 0x48) == 0) {
    lVar9 = FUN_1400294bc();
    if (*(int *)(lVar9 + 0x78) != -2) {
      lVar9 = FUN_1400294bc();
      iVar7 = *(int *)(lVar9 + 0x78);
      lVar9 = FUN_1400294bc();
      *(undefined4 *)(lVar9 + 0x78) = 0xfffffffe;
    }
  }
  else {
    lVar9 = FUN_1400294bc();
    if (*(int *)(lVar9 + 0x78) != -2) goto LAB_14002a955;
    iVar7 = *(int *)(param_4 + 0x48) + -2;
  }
  if (-2 < iVar7) {
    if (*(int *)(param_5 + 8) == 0) {
      uVar12 = 0;
    }
    else {
      uVar12 = *(byte *)((longlong)*(int *)(param_5 + 8) + *(longlong *)(param_4 + 8)) & 0xf;
      uVar12 = *(uint *)((byte *)((longlong)*(int *)(param_5 + 8) + *(longlong *)(param_4 + 8)) +
                        (-4 - (longlong)(char)(&DAT_140059588)[uVar12])) >>
               ((&DAT_140059598)[uVar12] & 0x1f);
    }
    if (iVar7 < (int)uVar12) {
      if ((((*(int *)param_1 == -0x1f928c9d) && (*(int *)(param_1 + 0x18) == 4)) &&
          (*(int *)(param_1 + 0x20) + 0xe66cfae0U < 3)) && (*(longlong *)(param_1 + 0x30) == 0)) {
        lVar9 = FUN_1400294bc();
        if (*(longlong *)(lVar9 + 0x20) == 0) {
          return;
        }
        lVar9 = FUN_1400294bc();
        param_1 = *(EHExceptionRecord **)(lVar9 + 0x20);
        lVar9 = FUN_1400294bc();
        local_168 = '\x01';
        param_3 = *(_CONTEXT **)(lVar9 + 0x28);
        FUN_140028b80(*(undefined8 *)(param_1 + 0x38));
        if (((*(int *)param_1 == -0x1f928c9d) && (*(int *)(param_1 + 0x18) == 4)) &&
           ((*(int *)(param_1 + 0x20) + 0xe66cfae0U < 3 && (*(longlong *)(param_1 + 0x30) == 0))))
        goto LAB_14002a955;
        lVar9 = FUN_1400294bc();
        if (*(longlong *)(lVar9 + 0x38) != 0) {
          lVar9 = FUN_1400294bc();
          p_Var3 = *(_s_ESTypeList **)(lVar9 + 0x38);
          lVar9 = FUN_1400294bc();
          *(undefined8 *)(lVar9 + 0x38) = 0;
          cVar4 = FUN_14002c374((longlong)param_1,(int *)p_Var3);
          if (cVar4 == '\0') {
            uVar5 = Is_bad_exception_allowed(p_Var3);
            if (uVar5 == '\0') {
                    /* WARNING: Subroutine does not return */
              FUN_14003f348();
            }
            __DestructExceptionObject((int *)param_1);
            FUN_14002b7ac((undefined8 *)&local_140);
                    /* WARNING: Subroutine does not return */
            _CxxThrowException(&local_140,(ThrowInfo *)&DAT_14006f818);
          }
        }
      }
      FH4::TryBlockMap4::TryBlockMap4((TryBlockMap4 *)local_d8,param_5,*(__uint64 *)(param_4 + 8));
      if (((*(int *)param_1 == -0x1f928c9d) && (*(int *)(param_1 + 0x18) == 4)) &&
         (*(int *)(param_1 + 0x20) + 0xe66cfae0U < 3)) {
        if (local_d8[0] != 0) {
          FUN_14002855c(&local_120,local_d8,iVar7);
          local_140 = local_120;
          iStack_13c = iStack_11c;
          uStack_138 = uStack_118;
          uStack_134 = uStack_114;
          if (uStack_118 < local_108) {
            lVar9 = CONCAT44(iStack_11c,local_120);
            local_160 = uStack_118;
            do {
              local_140 = *(int *)(lVar9 + 0x18);
              iStack_13c = *(int *)(lVar9 + 0x1c);
              uStack_138 = *(uint *)(lVar9 + 0x20);
              uStack_134 = *(undefined4 *)(lVar9 + 0x24);
              if ((local_140 <= iVar7) && (iVar7 <= iStack_13c)) {
                FUN_14002b61c(local_a8,(longlong)&local_140,*(longlong *)(param_4 + 8),
                              **(uint **)(param_4 + 0x10));
                uVar12 = local_a8[0];
                local_164 = 0;
                if (local_a8[0] != 0) {
                  do {
                    local_100 = local_90;
                    uStack_f8 = uStack_88;
                    local_e0 = local_70;
                    local_f0 = local_80;
                    uStack_e8 = uStack_78;
                    lVar10 = _GetThrowImageBase();
                    piVar11 = (int *)(lVar10 + 4 +
                                     (longlong)*(int *)(*(longlong *)(param_1 + 0x30) + 0xc));
                    lVar10 = _GetThrowImageBase();
                    for (iVar15 = *(int *)(lVar10 + *(int *)(*(longlong *)(param_1 + 0x30) + 0xc));
                        0 < iVar15; iVar15 = iVar15 + -1) {
                      lVar10 = _GetThrowImageBase();
                      iVar1 = *piVar11;
                      iVar8 = TypeMatchHelper<__FrameHandler4>
                                        ((HandlerType4 *)&local_100,
                                         (_s_CatchableType *)(lVar10 + iVar1),
                                         *(_s_ThrowInfo **)(param_1 + 0x30));
                      if (iVar8 != 0) {
                        CatchIt<__FrameHandler4>
                                  (param_1,param_2,param_3,param_4,param_5,
                                   (HandlerType4 *)&local_100,(_s_CatchableType *)(lVar10 + iVar1),
                                   (TryBlockMapEntry4 *)&local_140,param_7,local_128,local_168,
                                   param_6);
                        goto LAB_14002a7eb;
                      }
                      piVar11 = piVar11 + 1;
                    }
                    FUN_14002bc08((longlong)local_a8);
                    local_164 = local_164 + 1;
                  } while (local_164 != uVar12);
                }
              }
LAB_14002a7eb:
              uVar12 = **(byte **)(lVar9 + 8) & 0xf;
              bVar6 = (&DAT_140059598)[uVar12];
              pbVar13 = *(byte **)(lVar9 + 8) + -(longlong)(char)(&DAT_140059588)[uVar12];
              uVar12 = *(uint *)(pbVar13 + -4);
              *(byte **)(lVar9 + 8) = pbVar13;
              *(uint *)(lVar9 + 0x18) = uVar12 >> (bVar6 & 0x1f);
              bVar6 = (&DAT_140059598)[*pbVar13 & 0xf];
              pbVar13 = pbVar13 + -(longlong)(char)(&DAT_140059588)[*pbVar13 & 0xf];
              uVar12 = *(uint *)(pbVar13 + -4);
              *(byte **)(lVar9 + 8) = pbVar13;
              *(uint *)(lVar9 + 0x1c) = uVar12 >> (bVar6 & 0x1f);
              pbVar14 = pbVar13 + -(longlong)(char)(&DAT_140059588)[*pbVar13 & 0xf];
              *(uint *)(lVar9 + 0x20) =
                   *(uint *)(pbVar14 + -4) >> ((&DAT_140059598)[*pbVar13 & 0xf] & 0x1f);
              local_160 = local_160 + 1;
              *(byte **)(lVar9 + 8) = pbVar14;
              uVar2 = *(undefined4 *)pbVar14;
              *(byte **)(lVar9 + 8) = pbVar14 + 4;
              *(undefined4 *)(lVar9 + 0x24) = uVar2;
            } while (local_160 < local_108);
          }
        }
        if ((((byte)*param_5 & 0x40) != 0) &&
           (bVar6 = FUN_14002828c(param_4,(byte *)param_5), bVar6 == 0)) {
          lVar9 = FUN_1400294bc();
          *(EHExceptionRecord **)(lVar9 + 0x20) = param_1;
          lVar9 = FUN_1400294bc();
          *(_CONTEXT **)(lVar9 + 0x28) = param_3;
                    /* WARNING: Subroutine does not return */
          FUN_14003f348();
        }
      }
      else if (local_d8[0] != 0) {
        if (param_6 != '\0') goto LAB_14002a955;
        FindHandlerForForeignException<__FrameHandler4>
                  (param_1,param_2,param_3,param_4,param_5,iVar7,param_7,param_8);
      }
      lVar9 = FUN_1400294bc();
      if (*(longlong *)(lVar9 + 0x38) == 0) {
        return;
      }
    }
  }
LAB_14002a955:
                    /* WARNING: Subroutine does not return */
  FUN_14003c6dc();
}

