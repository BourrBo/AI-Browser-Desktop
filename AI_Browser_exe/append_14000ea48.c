// append @ 14000ea48

/* Library Function - Single Match
    public: class std::basic_string<char,struct std::char_traits<char>,class std::allocator<char> >
   & __ptr64 __cdecl std::basic_string<char,struct std::char_traits<char>,class std::allocator<char>
   >::append(unsigned __int64,char) __ptr64
   
   Library: Visual Studio 2017 Release */

basic_string<char,struct_std::char_traits<char>,class_std::allocator<char>_> * __thiscall
std::basic_string<char,std::char_traits<char>,std::allocator<char>_>::append
          (basic_string<char,std::char_traits<char>,std::allocator<char>_> *this,__uint64 param_1,
          char param_2)

{
  longlong lVar1;
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *pbVar2;
  
  lVar1 = *(longlong *)(this + 0x10);
  if ((ulonglong)(*(longlong *)(this + 0x18) - lVar1) < param_1) {
    this = (basic_string<char,std::char_traits<char>,std::allocator<char>_> *)
           FUN_140008640((undefined8 *)this,param_1,0,param_1,param_2);
  }
  else {
    *(__uint64 *)(this + 0x10) = lVar1 + param_1;
    pbVar2 = this;
    if (0xf < *(ulonglong *)(this + 0x18)) {
      pbVar2 = *(basic_string<char,std::char_traits<char>,std::allocator<char>_> **)this;
    }
    FUN_140028d10((undefined1 (*) [32])(pbVar2 + lVar1),param_2,param_1);
    (pbVar2 + lVar1)[param_1] = (basic_string<char,std::char_traits<char>,std::allocator<char>_>)0x0
    ;
  }
  return (basic_string<char,struct_std::char_traits<char>,class_std::allocator<char>_> *)this;
}

