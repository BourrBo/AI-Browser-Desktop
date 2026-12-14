// FUN_140029f88 @ 140029f88

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_140029f88(EHExceptionRecord *param_1,__uint64 *param_2,_CONTEXT *param_3,
                  _xDISPATCHER_CONTEXT *param_4,_s_FuncInfo *param_5,byte param_6,int param_7,
                  __uint64 *param_8)

{
  undefined8 *puVar1;
  _s_ESTypeList *p_Var2;
  longlong lVar3;
  uint uVar4;
  char cVar5;
  uchar uVar6;
  bool bVar7;
  int iVar8;
  int iVar9;
  int iVar10;
  longlong lVar11;
  int *piVar12;
  longlong *plVar13;
  uint uVar14;
  uint uVar16;
  undefined1 auStackY_168 [32];
  _s_TryBlockMapEntry *in_stack_fffffffffffffed0;
  undefined4 uVar17;
  uchar local_108;
  _CONTEXT *local_100;
  _s_CatchableType *local_e0;
  longlong local_d8;
  __uint64 *local_d0;
  int local_c8;
  int iStack_c4;
  int iStack_c0;
  uint uStack_bc;
  int local_b8;
  _s_FuncInfo *local_b0;
  undefined8 local_a8;
  undefined4 local_a0;
  undefined4 uStack_9c;
  uint uStack_98;
  undefined4 uStack_94;
  undefined4 local_90;
  undefined4 uStack_8c;
  uint uStack_88;
  undefined4 uStack_84;
  uint local_78;
  undefined8 local_70;
  undefined8 uStack_68;
  undefined4 local_60;
  ulonglong local_58;
  ulonglong uVar15;
  
  local_58 = DAT_140071348 ^ (ulonglong)auStackY_168;
  local_d0 = param_8;
  local_108 = '\0';
  iVar8 = __FrameHandler3::GetHandlerSearchState(param_2,param_4,param_5);
  if ((-2 < iVar8) && (iVar8 < param_5->maxState)) {
    local_100 = param_3;
    if ((*(int *)param_1 == -0x1f928c9d) &&
       (((*(int *)(param_1 + 0x18) == 4 && (*(int *)(param_1 + 0x20) + 0xe66cfae0U < 3)) &&
        (*(longlong *)(param_1 + 0x30) == 0)))) {
      lVar11 = FUN_1400294bc();
      if (*(longlong *)(lVar11 + 0x20) == 0) {
        return;
      }
      lVar11 = FUN_1400294bc();
      param_1 = *(EHExceptionRecord **)(lVar11 + 0x20);
      lVar11 = FUN_1400294bc();
      local_108 = '\x01';
      local_100 = *(_CONTEXT **)(lVar11 + 0x28);
      FUN_140028b80(*(undefined8 *)(param_1 + 0x38));
      if (((*(int *)param_1 == -0x1f928c9d) && (*(int *)(param_1 + 0x18) == 4)) &&
         ((*(int *)(param_1 + 0x20) + 0xe66cfae0U < 3 && (*(longlong *)(param_1 + 0x30) == 0))))
      goto LAB_14002a457;
      lVar11 = FUN_1400294bc();
      if (*(longlong *)(lVar11 + 0x38) != 0) {
        lVar11 = FUN_1400294bc();
        p_Var2 = *(_s_ESTypeList **)(lVar11 + 0x38);
        lVar11 = FUN_1400294bc();
        *(undefined8 *)(lVar11 + 0x38) = 0;
        cVar5 = FUN_14002c374((longlong)param_1,(int *)p_Var2);
        if (cVar5 == '\0') {
          uVar6 = Is_bad_exception_allowed(p_Var2);
          if (uVar6 == '\0') {
                    /* WARNING: Subroutine does not return */
            FUN_14003f348();
          }
          __DestructExceptionObject((int *)param_1);
          FUN_14002b7ac(&local_70);
                    /* WARNING: Subroutine does not return */
          _CxxThrowException(&local_70,(ThrowInfo *)&DAT_14006f818);
        }
      }
    }
    uVar17 = (undefined4)((ulonglong)in_stack_fffffffffffffed0 >> 0x20);
    local_a8 = *(undefined8 *)(param_4 + 8);
    local_b0 = param_5;
    if (((*(int *)param_1 == -0x1f928c9d) && (*(int *)(param_1 + 0x18) == 4)) &&
       (*(int *)(param_1 + 0x20) + 0xe66cfae0U < 3)) {
      if (param_5->nTryBlocks != 0) {
        FUN_14002841c((undefined8 *)&local_90,&local_b0,iVar8,(ulonglong *)param_4,(longlong)param_5
                     );
        uVar17 = (undefined4)((ulonglong)in_stack_fffffffffffffed0 >> 0x20);
        local_a0 = local_90;
        uStack_9c = uStack_8c;
        uStack_98 = uStack_88;
        uStack_94 = uStack_84;
        if (uStack_88 < local_78) {
          uVar16 = uStack_88;
          do {
            uVar15 = 0;
            lVar3 = *(longlong *)(CONCAT44(uStack_8c,local_90) + 8);
            lVar11 = (longlong)*(int *)(*(longlong *)CONCAT44(uStack_9c,local_a0) + 0x10) +
                     (ulonglong)uVar16 * 0x14;
            piVar12 = (int *)(lVar11 + lVar3);
            local_c8 = *piVar12;
            iStack_c4 = piVar12[1];
            iStack_c0 = piVar12[2];
            uVar4 = piVar12[3];
            local_b8 = *(int *)(lVar11 + 0x10 + lVar3);
            uStack_bc = uVar4;
            if (((local_c8 <= iVar8) && (iVar8 <= iStack_c4)) &&
               (local_d8 = (longlong)local_b8 + *(longlong *)(param_4 + 8), uVar4 != 0)) {
              do {
                puVar1 = (undefined8 *)(local_d8 + uVar15 * 0x14);
                local_70 = *puVar1;
                uStack_68 = puVar1[1];
                local_60 = *(undefined4 *)(local_d8 + 0x10 + uVar15 * 0x14);
                lVar11 = _GetThrowImageBase();
                piVar12 = (int *)(lVar11 + 4 +
                                 (longlong)*(int *)(*(longlong *)(param_1 + 0x30) + 0xc));
                lVar11 = _GetThrowImageBase();
                for (iVar10 = *(int *)(lVar11 + *(int *)(*(longlong *)(param_1 + 0x30) + 0xc));
                    0 < iVar10; iVar10 = iVar10 + -1) {
                  lVar11 = _GetThrowImageBase();
                  local_e0 = (_s_CatchableType *)(lVar11 + *piVar12);
                  iVar9 = TypeMatchHelper<__FrameHandler3>
                                    ((_s_HandlerType *)&local_70,local_e0,
                                     *(_s_ThrowInfo **)(param_1 + 0x30));
                  if (iVar9 != 0) {
                    in_stack_fffffffffffffed0 = (_s_TryBlockMapEntry *)&local_c8;
                    CatchIt<__FrameHandler3>
                              (param_1,param_2,local_100,param_4,param_5,(_s_HandlerType *)&local_70
                               ,local_e0,in_stack_fffffffffffffed0,param_7,local_d0,local_108,
                               param_6);
                    goto LAB_14002a2cb;
                  }
                  piVar12 = piVar12 + 1;
                }
                uVar14 = (int)uVar15 + 1;
                uVar15 = (ulonglong)uVar14;
              } while (uVar14 != uVar4);
            }
LAB_14002a2cb:
            uVar17 = (undefined4)((ulonglong)in_stack_fffffffffffffed0 >> 0x20);
            uVar16 = uVar16 + 1;
          } while (uVar16 < local_78);
        }
      }
      piVar12 = (int *)0x0;
      if ((0x19930520 < (param_5->magicNumber_and_bbtFlags & 0x1fffffff)) &&
         (((param_5->dispESTypeList != 0 &&
           (lVar11 = _GetImageBase(), lVar11 + (int)param_5->dispESTypeList != 0)) ||
          ((((uint)param_5->EHFlags >> 2 & 1) != 0 &&
           (bVar7 = FUN_140028260((ulonglong *)param_4,(longlong)param_5), !bVar7)))))) {
        if (((uint)param_5->EHFlags >> 2 & 1) != 0) {
          lVar11 = FUN_1400294bc();
          *(EHExceptionRecord **)(lVar11 + 0x20) = param_1;
          lVar11 = FUN_1400294bc();
          *(_CONTEXT **)(lVar11 + 0x28) = local_100;
                    /* WARNING: Subroutine does not return */
          FUN_14003f348();
        }
        if (param_5->dispESTypeList != 0) {
          lVar11 = _GetImageBase();
          piVar12 = (int *)(lVar11 + (int)param_5->dispESTypeList);
        }
        cVar5 = FUN_14002c374((longlong)param_1,piVar12);
        if (cVar5 == '\0') {
          plVar13 = FUN_14002832c((longlong *)param_2,(ulonglong *)param_4,(longlong)param_5,
                                  (longlong *)&local_e0);
          FUN_1400286c8(param_2,(ULONG_PTR)param_1,(ULONG_PTR)local_100,(ULONG_PTR)plVar13,0,
                        (ULONG_PTR)param_5,-1,CONCAT44(uVar17,0xffffffff),0,(undefined8 *)param_4,
                        param_6);
        }
      }
    }
    else if (param_5->nTryBlocks != 0) {
      if (param_6 != 0) goto LAB_14002a457;
      FUN_14002a95c(param_1,param_2,local_100,param_4,param_5,iVar8,param_7,param_8);
    }
    lVar11 = FUN_1400294bc();
    if (*(longlong *)(lVar11 + 0x38) == 0) {
      return;
    }
  }
LAB_14002a457:
                    /* WARNING: Subroutine does not return */
  FUN_14003c6dc();
}

