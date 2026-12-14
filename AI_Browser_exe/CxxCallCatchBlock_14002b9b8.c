// CxxCallCatchBlock @ 14002b9b8

/* Library Function - Single Match
    public: static void * __ptr64 __cdecl __FrameHandler4::CxxCallCatchBlock(struct
   _EXCEPTION_RECORD * __ptr64)
   
   Library: Visual Studio 2019 Release */

void * __cdecl __FrameHandler4::CxxCallCatchBlock(_EXCEPTION_RECORD *param_1)

{
  undefined8 uVar1;
  undefined8 uVar2;
  int *piVar3;
  ULONG_PTR UVar4;
  ULONG_PTR UVar5;
  int iVar6;
  longlong lVar7;
  undefined8 *puVar8;
  void *pvVar9;
  ULONG_PTR local_68 [7];
  
  lVar7 = FUN_1400294bc();
  uVar1 = *(undefined8 *)(lVar7 + 0x28);
  lVar7 = FUN_1400294bc();
  uVar2 = *(undefined8 *)(lVar7 + 0x20);
  piVar3 = (int *)param_1->ExceptionInformation[6];
  UVar4 = param_1->ExceptionInformation[4];
  local_68[0] = param_1->ExceptionInformation[5];
  local_68[1] = param_1->ExceptionInformation[9];
  UVar5 = param_1->ExceptionInformation[3];
  __except_validate_context_record(UVar4);
  lVar7 = FUN_1400294bc();
  *(int **)(lVar7 + 0x20) = piVar3;
  lVar7 = FUN_1400294bc();
  *(ULONG_PTR *)(lVar7 + 0x28) = UVar4;
  lVar7 = FUN_1400294bc();
  puVar8 = _CreateFrameInfo(local_68 + 3,*(undefined8 *)(*(longlong *)(lVar7 + 0x20) + 0x28));
  if (param_1->ExceptionInformation[7] != 0) {
    FUN_1400294bc();
  }
  pvVar9 = (void *)_CallSettingFrame_LookupContinuationIndex();
  if (((longlong)pvVar9 < 2) && (pvVar9 = (void *)local_68[(longlong)pvVar9], pvVar9 == (void *)0x0)
     ) {
                    /* WARNING: Subroutine does not return */
    FUN_14003c6dc();
  }
  _CallSettingFrame_NotifyContinuationAddr();
  FUN_140028aec((longlong)puVar8);
  if ((((*piVar3 == -0x1f928c9d) && (piVar3[6] == 4)) && (piVar3[8] + 0xe66cfae0U < 3)) &&
     (iVar6 = _IsExceptionObjectToBeDestroyed(*(longlong *)(piVar3 + 10)), iVar6 != 0)) {
    __DestructExceptionObject(piVar3);
  }
  lVar7 = FUN_1400294bc();
  *(undefined8 *)(lVar7 + 0x20) = uVar2;
  lVar7 = FUN_1400294bc();
  *(undefined8 *)(lVar7 + 0x28) = uVar1;
  lVar7 = FUN_1400294bc();
  *(int *)(lVar7 + 0x78) = (int)UVar5;
  lVar7 = FUN_1400294bc();
  *(undefined4 *)(lVar7 + 0x78) = 0xfffffffe;
  return pvVar9;
}

